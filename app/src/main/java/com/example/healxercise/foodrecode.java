package com.example.healxercise;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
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
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;

import org.w3c.dom.Text;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import devs.mulham.horizontalcalendar.HorizontalCalendar;
import devs.mulham.horizontalcalendar.utils.HorizontalCalendarListener;


public class foodrecode extends AppCompatActivity {
    String myNick;
    TextView calendarTextView;
    int year, month, day;

    ImageView gallery1, gallery2, gallery3, gallery4;
    ImageView foodImg;

    Dialog foodSave;
    Button foodBtn;
    Uri uri;
    String imgUrl;
    private ActivityResultLauncher<Intent> activityResultLauncher;
    private FirebaseDatabase mFirebaseDB = FirebaseDatabase.getInstance(); //파이어베이스 DB
    private DatabaseReference mDatabaseRef = mFirebaseDB.getReference("Healxercise").child("Food");
    private StorageReference mStorageRef = FirebaseStorage.getInstance().getReference("Healxercise").child("Food");


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        myNick = HomeFragment.nickname;
        setContentView(R.layout.foodrecord);

        foodBtn = findViewById(R.id.saveDietBtn);
        gallery1 = findViewById(R.id.gallery1);
        gallery2 = findViewById(R.id.gallery2);
        gallery3 = findViewById(R.id.gallery3);
        gallery4 = findViewById(R.id.gallery4);

        gallery1.setImageResource(R.drawable.salad);
        gallery2.setImageResource(R.drawable.ic_outline_photo_camera_24);
        gallery3.setImageResource(R.drawable.ic_outline_photo_camera_24);
        gallery4.setImageResource(R.drawable.ic_outline_photo_camera_24);

//        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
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

        horizontalCalendar.setCalendarListener(new HorizontalCalendarListener() {
            @Override
            public void onDateSelected(Calendar date, int position) {

                year = date.get(Calendar.YEAR);
                month = date.get(Calendar.MONTH) + 1;
                day = date.get(Calendar.DAY_OF_MONTH);

                calendarTextView.setText(year + "년" + month + "월" + day + "일");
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
                //TODO. 식단 저장
                FoodListItem foodListItem = new FoodListItem(foodTxt.getText().toString(), imgUrl);
                mDatabaseRef.child(myNick).child(date).child(foodMeal.getSelectedItem().toString()).setValue(foodListItem);
                uploadImageToFirebaseStorage(uri);
                foodSave.dismiss();
                Toast.makeText(foodrecode.this, "식단 입력 완료!", Toast.LENGTH_SHORT).show();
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
            StorageReference fileReference = mStorageRef.child(System.currentTimeMillis() + "." + getFileExtension(uri));

            fileReference.putFile(uri).addOnSuccessListener(taskSnapshot -> {
                imgUrl = uri.toString();
                Toast.makeText(foodrecode.this, "이미지 업로드 성공", Toast.LENGTH_SHORT).show();
            }).addOnFailureListener(e -> {
                Toast.makeText(foodrecode.this, "이미지 업로드 실패", Toast.LENGTH_SHORT).show();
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

class FoodListAdapter extends BaseAdapter {
    ArrayList<FoodListItem> items = new ArrayList<FoodListItem>();
    Context context;

    @Override
    public int getCount() {
        return items.size();
    }

    @Override
    public Object getItem(int position) {
        return items.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @SuppressLint("ViewHolder")
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        context = parent.getContext();
        FoodListItem foodListItem = items.get(position);

        LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        convertView = inflater.inflate(R.layout.posting_list, parent, false);

        TextView foodMeal = convertView.findViewById(R.id.postingTitle);
        TextView foodText = convertView.findViewById(R.id.postingContent);
        TextView foodTime = convertView.findViewById(R.id.postingDate);
        ImageView foodImage = convertView.findViewById(R.id.postingImage);
        LinearLayout linearLayout = convertView.findViewById(R.id.postingLayout);

        foodText.setText(foodListItem.getFoodText());

        return convertView;
    }
}

class FoodListItem {
    private String foodMeal; //식사 종류
    private String foodText; //식사 내용
    private String foodImg; //식사 이미지

    public FoodListItem() {
    } //생성자 메소드

    public void setfoodText(String foodText) {
        this.foodText = foodText;
    }

    public String getFoodText() {
        return foodText;
    }

    public void setFoodImg(String foodImg) {
        this.foodImg = foodImg;
    }

    public String getFoodImg() {
        return foodImg;
    }

    FoodListItem(String foodText, String foodImg) {
        this.foodText = foodText;
        this.foodImg = foodImg;
    }
}
