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
import android.widget.ProgressBar;
import android.widget.ScrollView;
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

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;

public class ChallengeFragment extends Fragment implements CircleProgressBar.ProgressFormatter {

    private AppCompatActivity chal;
    private FirebaseAuth mFirebaseAuth; //파이어베이스 인증
    private DatabaseReference mDatabaseRef; //실시간
    public static int challDate = 7;
    public static int challType = 1;

    public static int proximityCount;
    public static int progressDate;

    public static int percentage;

    //public static String u_nickname = "jaewon";

    ImageView challImg;
    TextView currentDateTV;
    TextView currentProgressPer;
    ProgressBar currentProgressbar;
    ListView listView;
    CustomAdapter adapter;
    ArrayList<mydata> data;
    ScrollView scrollChall;

    Button giveUpChall, completeChall;

    View dialogView;

    private static final String DEFAULT_PATTERN = "%d%%";

    public void onAttach(Context context) {
        super.onAttach(context);
//        challDate = 7;
//        challType = 1;
        chal = (AppCompatActivity) context;
        //updateChallData();
    }

    @Override
    public void onResume() {
        super.onResume();
        updateChallData();
        if (challType == 1) {
            challImg.setImageResource(R.drawable.situps);
        } else if (challType == 2) {
            challImg.setImageResource(R.drawable.squats);
        } else if (challType == 3) {
            challImg.setImageResource(R.drawable.pushups);
        }
        currentProgressPer.setText("Total  " + String.format("%.1f", calProgressPer()) + "%");
        currentDateTV.setText((progressDate + 1) + "일차 / " + challDate + "일차");
        if (progressDate == challDate) {
            currentDateTV.setText((progressDate) + "일차 / " + challDate + "일차");
        }
        percentage = (int) Math.round(calProgressPer());
        currentProgressbar.setProgress(percentage);
        data.clear();

        if (progressDate < 7) {
            for (int i = 0; i < 7; i++) {
                // 변경된 부분: 데이터 모델을 생성하여 리스트에 추가
                if (i == challDate)
                    break;
                if (i < progressDate) {
                    data.add(new mydata(i + 1, 100));
                } else if (i == progressDate) {
                    if (proximityCount == 100) {
                        data.add(new mydata(i + 1, 0));
                        continue;
                    }
                    data.add(new mydata(i + 1, proximityCount));
                } else {
                    data.add(new mydata(i + 1, 0));
                }
            }
        } else {
            for (int i = 0; i < progressDate + 1; i++) {
                // 변경된 부분: 데이터 모델을 생성하여 리스트에 추가
                if (i == challDate)
                    break;
                if (i < progressDate) {
                    data.add(new mydata(i + 1, 100));
                } else if (i == progressDate) {
                    if (proximityCount == 100) {
                        data.add(new mydata(i + 1, 0));
                        continue;
                    }
                    data.add(new mydata(i + 1, proximityCount));
                } else {
                    data.add(new mydata(i + 1, 0));
                }
            }
        }

//        adapter.notifyDataSetChanged();
//        setListViewHeightBasedOnChildren(listView);

        adapter = new CustomAdapter(requireActivity(), R.layout.chal_listview, data);
        listView.setAdapter(adapter);
        setListViewHeightBasedOnChildren(listView);

        if (progressDate > 7) {
            scrollChall.fullScroll(ScrollView.FOCUS_DOWN);
        }
        if (progressDate == challDate) {
            completeChall.setVisibility(View.VISIBLE);
        }else{
            completeChall.setVisibility(View.INVISIBLE);
        }

        //        data.add(new mydata(1,10));
//        data.add(new mydata(2,40));


//        for (int i = 0; i < challDate; i++) {
//            data.add((i + 1) + "일차");
//        }
//        adapter = new CustomAdapter(requireActivity(), R.layout.chal_listview, data);
//        listView.setAdapter(adapter);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_challenge, container, false);

        TextView title = view.findViewById(R.id.toolbar_title);

        currentDateTV = view.findViewById(R.id.currentDateTV);
        currentProgressPer = view.findViewById(R.id.currentProgressPer);
        currentProgressbar = view.findViewById(R.id.currentProgressbar);
        challImg = view.findViewById(R.id.challImg);
        scrollChall = view.findViewById(R.id.scrollChall);

        giveUpChall = view.findViewById(R.id.giveUpChall);
        completeChall = view.findViewById(R.id.completeChall);

        title.setText("챌린지");
        //currentDateTV.setText((progressDate + 1) + "일차");
        //currentProgressPer.setText("Total  " + calProgressPer() + "%");
//        currentProgressbar.setIndeterminate(false);
//        //currentProgressbar.setProgress(20);
//       // if(percentage<100&& percentage>0){

        //  }
        // else{
        //    Toast.makeText(getContext(), (int) Math.round(calProgressPer()) + "안댐", Toast.LENGTH_SHORT).show();
        // }
//        currentProgressbar.setProgress((int) Math.round(calProgressPer()));
//        currentProgressbar.getProgressDrawable().setColorFilter(
//                getResources().getColor(R.color.black),
//                android.graphics.PorterDuff.Mode.SRC_IN
//        );

//        dialogView = (View) View.inflate(requireActivity(), R.layout.challeng_dalog, null);
//        AlertDialog.Builder dlg = new AlertDialog.Builder(requireActivity());
//        dlg.setView(dialogView);
//        dlg.setPositiveButton("확인", null);
//        dlg.show();

//        getSupportActionBar().setDisplayHomeAsUpEnabled(true); //툴바 뒤로가기

        listView = view.findViewById(R.id.chall_list);
        data = new ArrayList<>();

        adapter = new CustomAdapter(requireActivity(), R.layout.chal_listview, data);
        listView.setAdapter(adapter);
        setListViewHeightBasedOnChildren(listView);
        scrollChall.fullScroll(ScrollView.FOCUS_DOWN);

//        if (challType == 1) {
//            challImg.setImageResource(R.drawable.situps);
//        } else if (challType == 2) {
//            challImg.setImageResource(R.drawable.squats);
//        } else if (challType == 3) {
//            challImg.setImageResource(R.drawable.pushups);
//        }
//        data.clear();
//        for (int i = 0; i < challDate; i++) {
//            data.add((i + 1) + "일차");
//        }
//        adapter = new CustomAdapter(requireActivity(), R.layout.chal_listview, data);
//        listView.setAdapter(adapter);
//        setListViewHeightBasedOnChildren(listView);

        currentDateTV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                scrollChall.fullScroll(ScrollView.FOCUS_DOWN);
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
                        mDatabaseRef.child("UserAccount").child(HomeFragment.nickname).child("Challenge").removeValue().addOnSuccessListener(new OnSuccessListener<Void>() {
                            @Override
                            public void onSuccess(Void aVoid) {
                                Toast.makeText(getContext(), "챌린지 포기", Toast.LENGTH_SHORT).show();
                                proximityCount = 0;
                                progressDate = 0;
                                percentage = 0;
                                challDate = 7;
                                challType = 1;

                                Intent intent = new Intent(getActivity(), MainPage.class);
                                startActivity(intent);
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
        completeChall.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dialogView = (View) View.inflate(requireActivity(), R.layout.challeng_dalog, null);
                AlertDialog.Builder dlg = new AlertDialog.Builder(requireActivity());
                dlg.setMessage("챌린지를 완료하시겠습니까?");
                dlg.setPositiveButton("확인", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        Calendar date = Calendar.getInstance();
                        SimpleDateFormat theDate = new SimpleDateFormat("yyyy-MM-dd");
                        String exerDate = theDate.format(date.getTime());

                        UserChallengeList account = new UserChallengeList();
                        //account.setNickname(u_nickname);
                        account.setTotalDate(challDate);
                        account.setCompleteDate(exerDate);
                        account.setChallType(challType);

                        // setValue : db에 insert
                        mDatabaseRef.child("UserAccount").child(HomeFragment.nickname).child("CompleteChallenge").child(exerDate).setValue(account);
                        mDatabaseRef.child("UserAccount").child(HomeFragment.nickname).child("Challenge").removeValue().addOnSuccessListener(new OnSuccessListener<Void>() {
                            @Override
                            public void onSuccess(Void aVoid) {
                                Toast.makeText(getContext(), "챌린지 완료", Toast.LENGTH_SHORT).show();
                                proximityCount = 0;
                                progressDate = 0;
                                percentage = 0;
                                challDate = 7;
                                challType = 1;

                                Intent intent = new Intent(getActivity(), MainPage.class);
                                startActivity(intent);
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
                //포지션 및 id는 리스트뷰 순서를 나타냄 0부터
                if (position != progressDate) {
                    return;
                }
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

    public class CustomAdapter extends ArrayAdapter<mydata> {
        private Context context;
        private int layoutResourceId;
        private ArrayList<mydata> data;

        public CustomAdapter(Context context, int layoutResourceId, ArrayList<mydata> data) {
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

            mydata item = data.get(position);
            holder.textView.setText(item.getDay() + "일차");
            holder.circleProgressBar.setProgress(item.getProgress());

            if (position != progressDate) {
                // 비활성화를 수행하는 코드
                row.setEnabled(false);
                row.setOnClickListener(null);  // 클릭 이벤트 비활성화
            }

            return row;
        }

        class ViewHolder {
            TextView textView;
            CircleProgressBar circleProgressBar;
        }
    }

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

    public class mydata {
        private int day;
        private int progress;

        public mydata(int day, int progress) {
            this.day = day;
            this.progress = progress;
        }

        public int getDay() {
            return day;
        }

        public int getProgress() {
            return progress;
        }

        public void setProgress(int progress) {
            this.progress = progress;
        }
    }

    public double calProgressPer() {
        if (proximityCount == 100) {
            return (((100 * progressDate)) * 100) / (challDate * 100.0);
        }
        return (((100 * progressDate) + proximityCount) * 100) / (challDate * 100.0);
    }

    public void updateChallData() {
        mDatabaseRef = FirebaseDatabase.getInstance().getReference("Healxercise");
        mDatabaseRef.child("UserAccount").child(HomeFragment.nickname).child("Challenge").addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                UserChallenge value = snapshot.getValue(UserChallenge.class);
                if (value != null) {
                    challType = value.getChallType();
                    challDate = value.getTotalDate();
                    proximityCount = value.getCurrentCount();
                    progressDate = value.getProgressDate();
                } else {
                    Intent intent = new Intent(getContext(), ChallengeDialog.class);
                    startActivity(intent);
//                    Intent i = new Intent(getContext(), ChallengeDialog.class);
//                    i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
//                    startActivity(i);
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError databaseError) {
                // 디비를 가져오던중 에러 발생 시
                Log.e("ChallengeFragment", String.valueOf(databaseError.toException())); // 에러문 출력
            }
        });
    }
}
