package com.example.healxercise;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import org.w3c.dom.Text;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;

public class MatchingListItemAdapter extends BaseAdapter {
    ArrayList<MatchingListItem> meetItems = new ArrayList<MatchingListItem>();
    Context context;

    @Override
    public int getCount() {
        return meetItems.size();
    }

    @Override
    public Object getItem(int position) {
        return meetItems.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        context = parent.getContext();
        MatchingListItem listItem = meetItems.get(position);

        //listview item을 inflate해서 convertview를 참조합니다.
        if (convertView == null) {
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            convertView = inflater.inflate(R.layout.matchinglistview_item, parent, false);
        }

        //화면에 보여질 데이터를 참조합니다.
        TextView titleText = convertView.findViewById(R.id.meetTitle);
        TextView dateText = convertView.findViewById(R.id.meetDate);
        TextView lvlText = convertView.findViewById(R.id.meetLvl);
        TextView schdlText = convertView.findViewById(R.id.meetSchedule);
        TextView meetTime = convertView.findViewById(R.id.meetTime);

        titleText.setText(listItem.getTitle());
        dateText.setText(listItem.getTheDate());
        lvlText.setText(listItem.getLevel());
        meetTime.setText(listItem.getTheHour() + ":" + listItem.getTheMinute());

        //사람 많거나 시간 지났으면 마감

        DatabaseReference nowPeople = FirebaseDatabase.getInstance().getReference("Healxercise").child("UserAccount").child(listItem.getNickname()).child("Matching").child(listItem.getMatchingId()).child("HeadCount");
        nowPeople.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
               int now = (int)snapshot.getChildrenCount();
               int max = Integer.parseInt(listItem.getNop());
               if(now < max)
               {
                   schdlText.setText("신청 중");
                   ViewCompat.setBackgroundTintList(schdlText, ColorStateList.valueOf(0xFFFE792E));
               }
               else
               {
                   schdlText.setText("마감");
                   ViewCompat.setBackgroundTintList(schdlText, ColorStateList.valueOf(0xFF808080));

               }

                Date currentDate = new Date();
                SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
                String formattedDate = dateFormat.format(currentDate);
                Log.d("오늘은", formattedDate);
                Date today=null;
                try {
                    today = dateFormat.parse(formattedDate);
                }catch (ParseException e)
                {
                    e.printStackTrace();
                }
                String matchDate = listItem.getTheDate()+" "+listItem.getTheHour()+":"+listItem.getTheMinute();
                Date matchingDate=null;
                try{
                    matchingDate = dateFormat.parse(matchDate);
                }catch (ParseException e){
                    e.printStackTrace();
                }

                int result = today.compareTo(matchingDate);

                if (result > 0)
                {
                    schdlText.setText("마감");
                    ViewCompat.setBackgroundTintList(schdlText, ColorStateList.valueOf(0xFF808080));
                }

            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });



        convertView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent1 = new Intent(context, MatchingDetail.class);
                intent1.putExtra("matchingId", listItem.getMatchingId());
                intent1.putExtra("nickname", listItem.getNickname());
                intent1.putExtra("nop",listItem.getNop());
                intent1.putExtra("location",listItem.getLocation());
                Log.d("matchingId", listItem.getMatchingId());
                Log.d("nickname", listItem.getNickname());
                Log.d("nop", listItem.getNop());
                Log.d("location", listItem.getLocation());
                context.startActivity(intent1);
            }
        });

        return convertView; //convertView View 객체를 리턴합니다.
    }


    public void addItem(MatchingListItem item) {
        meetItems.add(item);

        meetItems.sort(new Comparator<MatchingListItem>() {
            @Override
            public int compare(MatchingListItem matchingListItem, MatchingListItem t1) {
                return matchingListItem.getDate().before(t1.getDate()) ? -1 : 0;
            }
        });
    }
}