package com.example.healxercise;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

public class GymListItemAdapter extends BaseAdapter {
    ArrayList<GymListItem> gymItems = new ArrayList<GymListItem>();
    Context context;

    @Override
    public int getCount() {
        return gymItems.size();
    }

    @Override
    public Object getItem(int position) {
        return gymItems.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        context = parent.getContext();
        GymListItem listItem = gymItems.get(position);

        //listview item을 inflate해서 convertview를 참조합니다.
        if (convertView == null) {
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            convertView = inflater.inflate(R.layout.gymlistview_item, parent, false);
        }

        //화면에 보여질 데이터를 참조합니다.
        ImageView gymImage = convertView.findViewById(R.id.gymImage);
        TextView nameText = convertView.findViewById(R.id.gymName);
        TextView repText = convertView.findViewById(R.id.gymReputation);
        TextView addressText = convertView.findViewById(R.id.gymAddress);
        TextView numberText = convertView.findViewById(R.id.gymNumber);
        TextView distance = convertView.findViewById(R.id.gymDistance);

        gymImage.setImageResource(R.drawable.gymimage);
        nameText.setText(listItem.getGymName());
        repText.setText(listItem.getGymRep());
        addressText.setText(listItem.getGymAdd());
        numberText.setText(listItem.getGymNumber());
        distance.setText(listItem.getGymDistance());

        return convertView; //convertView View 객체를 리턴합니다.
    }

    public void addItem(GymListItem item) {
        gymItems.add(item);
    }
}
