package com.example.healxercise;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.provider.MediaStore;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.MimeTypeMap;
import android.widget.ArrayAdapter;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.Gallery;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.Firebase;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;
import com.squareup.picasso.Picasso;

import org.w3c.dom.Text;

import java.net.URI;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import devs.mulham.horizontalcalendar.HorizontalCalendar;
import devs.mulham.horizontalcalendar.utils.HorizontalCalendarListener;


public class foodrecode extends AppCompatActivity {
    String myNick = HomeFragment.nickname;
    ;
    TextView calendarTextView;
    int year, month, day;

    ImageView gallery1, gallery2, gallery3, gallery4;
    ImageView foodImg;

    Dialog foodSave;
    FloatingActionButton foodBtn;
    Uri uri;
    String link;

    public String foodArray[] = new String[3];
    public FoodListAdapter adapter;
    ItemAdapter itemAdapter;
    ListView listView;
    private ActivityResultLauncher<Intent> activityResultLauncher;
    private FirebaseDatabase mFirebaseDB = FirebaseDatabase.getInstance(); //파이어베이스 DB
    private DatabaseReference mDatabaseRef = mFirebaseDB.getReference("Healxercise").child("Food");
    private StorageReference mStorageRef = FirebaseStorage.getInstance().getReference("Healxercise").child("Food");


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.foodrecord);
        listView = findViewById(R.id.foodList);
        foodBtn = findViewById(R.id.saveDietBtn);

        calendarTextView = findViewById(R.id.cal_textview);

        Calendar startDate = Calendar.getInstance();
        startDate.add(Calendar.MONTH, -1);

        Calendar endDate = Calendar.getInstance();
        endDate.add(Calendar.MONTH, 1);

        HorizontalCalendar horizontalCalendar = new HorizontalCalendar.Builder(this, R.id.calview).range(startDate, endDate).datesNumberOnScreen(7).build();

        year = startDate.get(Calendar.YEAR);
        month = startDate.get(Calendar.MONTH) + 2;
        day = startDate.get(Calendar.DAY_OF_MONTH);

        calendarTextView.setText(year + "년" + month + "월" + day + "일");

        //달력을 켜는 기능
        horizontalCalendar.setCalendarListener(new HorizontalCalendarListener() {
            @Override
            public void onDateSelected(Calendar date, int position) {
                year = date.get(Calendar.YEAR);
                month = date.get(Calendar.MONTH) + 1;
                day = date.get(Calendar.DAY_OF_MONTH);

                calendarTextView.setText(year + "년" + month + "월" + day + "일");


                adapter = new FoodListAdapter();

                DatabaseReference foodRef = mDatabaseRef.child(myNick).child(year + "-" + month + "-" + day);

                foodRef.addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        for (DataSnapshot foodSnap : snapshot.getChildren()) {
                            String meal = foodSnap.getKey();
                            DatabaseReference mealRef = foodRef.child(meal);

                            mealRef.addListenerForSingleValueEvent(new ValueEventListener() {
                                @Override
                                public void onDataChange(@NonNull DataSnapshot snapshot) {
                                    if (snapshot.exists()) {
                                        foodArray[0] = snapshot.child("foodText").getValue(String.class);
                                        StorageReference foodImgRef = mStorageRef.child(myNick).child(snapshot.child("foodImg").getValue().toString());
                                        Log.e("d", foodImgRef.toString());
                                        foodImgRef.getDownloadUrl().addOnSuccessListener(new OnSuccessListener<Uri>() {
                                            @Override
                                            public void onSuccess(Uri uri) {
                                                adapter.addItem(new FoodListItem(meal, foodArray[0], uri));
                                                listView.setAdapter(adapter);
                                            }
                                        });

                                        Log.e("adapter", foodArray[0]);
                                    }
                                }

                                @Override
                                public void onCancelled(@NonNull DatabaseError error) {

                                }
                            });
                        }
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {

                    }
                });
            }
        });

        //음식 저장 다이얼로그 출력
        foodBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                foodSave = new Dialog(foodrecode.this);
                foodSave.requestWindowFeature(Window.FEATURE_NO_TITLE);
                foodSave.setContentView(R.layout.fooddialog);
                showDialog();
            }
        });

        //이미지를 업로드하기 위한 메소드
        activityResultLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback<ActivityResult>() {
            @Override
            public void onActivityResult(ActivityResult result) {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    uri = result.getData().getData();
                    foodImg.setImageURI(uri);
                    Log.e("image", uri.toString());
                }
            }
        });
    }

    //다이얼로그를 띄우고 데이터베이스에 값을 저장받는 메소드
    public void showDialog() {
        foodSave.show();
        Spinner foodMeal = foodSave.findViewById(R.id.foodTimeInput);
        TextView foodTxt = foodSave.findViewById(R.id.foodExpInput);
        foodImg = foodSave.findViewById(R.id.foodImage);
        Button saveBtn = foodSave.findViewById(R.id.submitBtn);
        Button cancelBtn = foodSave.findViewById(R.id.cancelBtn);

        String[] meals = {"아침", "점심", "저녁", "간식", "야식", "브런치"};
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(foodrecode.this, android.R.layout.simple_spinner_item, meals);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        foodMeal.setAdapter(adapter);

        String date = String.valueOf(year) + "-" + String.valueOf(month) + "-" + String.valueOf(day);
        String meal = foodMeal.getSelectedItem().toString();

        foodImg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
                intent.setType("image/*");
                activityResultLauncher.launch(intent);
            }
        });
        saveBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (uri != null && !foodTxt.getText().equals("")) {
                    uploadImageToFirebaseStorage(uri);
                    FoodListItem foodListItem = new FoodListItem(foodTxt.getText().toString(), link);
                    mDatabaseRef.child(myNick).child(date).child(foodMeal.getSelectedItem().toString()).setValue(foodListItem);
                    foodSave.dismiss();
                    Toast.makeText(foodrecode.this, "식단 입력 완료!", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(foodrecode.this, "식단과 사진을 입력해주세요!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        cancelBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                foodSave.dismiss();
            }
        });
    }

    private void uploadImageToFirebaseStorage(Uri uri) {
        if (uri != null) {
            link = System.currentTimeMillis() + "." + getFileExtension(uri);
            StorageReference fileReference = mStorageRef.child(myNick).child(link);

            fileReference.putFile(uri).addOnSuccessListener(taskSnapshot -> {
                Log.e("Success", "link");
            }).addOnFailureListener(e -> {
                Log.e("Failed", "link");
            });
        } else {
            Toast.makeText(foodrecode.this, "파일이 정해지지 않았습니다", Toast.LENGTH_SHORT).show();
        }
    }

    private String getFileExtension(Uri uri) {
        ContentResolver contentResolver = getContentResolver();
        MimeTypeMap mimeTypeMap = MimeTypeMap.getSingleton();
        return mimeTypeMap.getExtensionFromMimeType(contentResolver.getType(uri));
    }
}