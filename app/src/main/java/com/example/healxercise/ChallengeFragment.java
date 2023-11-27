package com.example.healxercise;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.dinuscxj.progressbar.CircleProgressBar;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class ChallengeFragment extends Fragment implements CircleProgressBar.ProgressFormatter {

    private AppCompatActivity chal;
    private FirebaseAuth mFirebaseAuth; //파이어베이스 인증
    private DatabaseReference mDatabaseRef; //실시간
    public static int challDate = 7;
    public static int challType = 1;

    ImageView challImg;
    ListView listView;
    CustomAdapter adapter;
    ArrayList<String> data;

    Button giveUpChall;

    View dialogView;

    private static final String DEFAULT_PATTERN = "%d%%";

    public void onAttach(Context context) {
        super.onAttach(context);
        chal = (AppCompatActivity) context;
    }

    @Override
    public void onResume() {
        super.onResume();
        if (challType == 1) {
            challImg.setImageResource(R.drawable.situps);
        } else if (challType == 2) {
            challImg.setImageResource(R.drawable.squats);
        } else if (challType == 3) {
            challImg.setImageResource(R.drawable.pushups);
        }
        data.clear();
        for (int i = 0; i < challDate; i++) {
            data.add((i + 1) + "일차");
        }
        adapter = new CustomAdapter(requireActivity(), R.layout.chal_listview, data);
        listView.setAdapter(adapter);
        setListViewHeightBasedOnChildren(listView);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_challenge, container, false);

        TextView title = view.findViewById(R.id.toolbar_title);
        challImg = view.findViewById(R.id.challImg);

        giveUpChall = view.findViewById(R.id.giveUpChall);
        mFirebaseAuth = FirebaseAuth.getInstance();
        mDatabaseRef = FirebaseDatabase.getInstance().getReference("Healxercise");

        title.setText("챌린지");

//        dialogView = (View) View.inflate(requireActivity(), R.layout.challeng_dalog, null);
//        AlertDialog.Builder dlg = new AlertDialog.Builder(requireActivity());
//        dlg.setView(dialogView);
//        dlg.setPositiveButton("확인", null);
//        dlg.show();

//        getSupportActionBar().setDisplayHomeAsUpEnabled(true); //툴바 뒤로가기

        listView = view.findViewById(R.id.chall_list);
        data = new ArrayList<>();

//        data.add("1일차");
//        data.add("2일차");
//        data.add("3일차");
//        data.add("4일차");
//        data.add("5일차");
//        data.add("6일차");
//        data.add("7일차");
//        data.add("8일차");
        String u_nickname = "jaewon";
        mDatabaseRef.child("UserAccount").child(u_nickname).child("Challenge").child("challType").addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                Integer value = snapshot.getValue(Integer.class);
                if (value != null) {
                    //값이 있으면
                    // 값 가져오기
                } else {
                    Intent intent = new Intent(getContext(), ChallengeDialog.class);
                    startActivity(intent);
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError databaseError) {
                // 디비를 가져오던중 에러 발생 시
                Log.e("ChallengeFragment", String.valueOf(databaseError.toException())); // 에러문 출력
            }
        });
        giveUpChall.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dialogView = (View) View.inflate(requireActivity(), R.layout.challeng_dalog, null);
                AlertDialog.Builder dlg = new AlertDialog.Builder(requireActivity());
                dlg.setMessage("챌린지를 포기하시겠습니까?");
                dlg.setPositiveButton("확인", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        mDatabaseRef.child("UserAccount").child(u_nickname).child("Challenge").removeValue().addOnSuccessListener(new OnSuccessListener<Void>() {
                            @Override
                            public void onSuccess(Void aVoid) {
                                Toast.makeText(getContext(), "챌린지 포기", Toast.LENGTH_SHORT).show();
                                HomeFragment homeFragment = new HomeFragment(); // HomeFragment는 실제 프래그먼트 클래스명으로 변경해야 합니다.
                                getActivity().getSupportFragmentManager().beginTransaction().replace(container.getId(), homeFragment).commit();

                            }
                        }).addOnFailureListener(new OnFailureListener() {
                            @Override
                            public void onFailure(@NonNull Exception e) {
                                System.out.println("error: " + e.getMessage());
                                Toast.makeText(getContext(), "다시 시도해주세요", Toast.LENGTH_SHORT).show();
                            }
                        });
                    }
                });

                dlg.setNegativeButton("취소", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                    }
                });
                AlertDialog dialog = dlg.create();
                dialog.show();
            }
        });

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Intent intent = new Intent(requireActivity(), Sensorchall.class);
                startActivity(intent);
            }
        });
        return view;
    }

    @Override
    public CharSequence format(int progress, int max) {
        return String.format(DEFAULT_PATTERN, (int) ((float) progress / (float) max * 100));
    }

    public class CustomAdapter extends ArrayAdapter<String> {
        private Context context;
        private int layoutResourceId;
        private ArrayList<String> data;

        public CustomAdapter(Context context, int layoutResourceId, ArrayList<String> data) {
            super(context, layoutResourceId, data);
            this.context = context;
            this.layoutResourceId = layoutResourceId;
            this.data = data;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            View row = convertView;
            CustomAdapter.ViewHolder holder;

            if (row == null) {
                LayoutInflater inflater = ((Activity) context).getLayoutInflater();
                row = inflater.inflate(layoutResourceId, parent, false);

                holder = new CustomAdapter.ViewHolder();
                holder.textView = row.findViewById(R.id.day);
                holder.circleProgressBar = row.findViewById(R.id.circlebar);

                row.setTag(holder);
            } else {
                holder = (CustomAdapter.ViewHolder) row.getTag();
            }

            String item = data.get(position);
            holder.textView.setText(item);
            holder.circleProgressBar.setProgress(0);

            return row;
        }

        class ViewHolder {
            TextView textView;
            CircleProgressBar circleProgressBar;
        }
    }

    //    public boolean onOptionsItemSelected(MenuItem item) {
//        switch (item.getItemId()) {
//            case android.R.id.home :
//                finish();
//        }
//        return super.onOptionsItemSelected(item);
//    }
    public static void setListViewHeightBasedOnChildren(ListView listView) {
        ListAdapter listAdapter = listView.getAdapter();
        if (listAdapter == null) {
            //pre - conditionreturn;
        }
        int totalHeight = 0;
        int desiredWidth = View.MeasureSpec.makeMeasureSpec(listView.getWidth(),
                View.MeasureSpec.AT_MOST);
        for (int i = 0; i < listAdapter.getCount(); i++) {
            View listItem = listAdapter.getView(i, null, listView);
            listItem.measure(desiredWidth, View.MeasureSpec.UNSPECIFIED);
            totalHeight += listItem.getMeasuredHeight();
        }
        ViewGroup.LayoutParams params = listView.getLayoutParams();
        params.height = totalHeight + (listView.getDividerHeight() *
                (listAdapter.getCount() - 1));
        listView.setLayoutParams(params);
        listView.requestLayout();
    }


}
