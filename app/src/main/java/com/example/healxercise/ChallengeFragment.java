package com.example.healxercise;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.dinuscxj.progressbar.CircleProgressBar;

import java.util.ArrayList;

public class ChallengeFragment extends Fragment implements CircleProgressBar.ProgressFormatter {

    private AppCompatActivity chal;
    ListView listView;
    CustomAdapter adapter;
    ArrayList<String> data;

    View dialogView;

    private static final String DEFAULT_PATTERN = "%d%%";

    public void onAttach(Context context) {
        super.onAttach(context);
        chal = (AppCompatActivity) context;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_challenge, container, false);

        TextView title = view.findViewById(R.id.toolbar_title);

        title.setText("챌린지");
        Intent intent = new Intent(getContext(),ChallengeDialog.class);
        startActivity(intent);

//        dialogView = (View) View.inflate(requireActivity(), R.layout.challeng_dalog, null);
//        AlertDialog.Builder dlg = new AlertDialog.Builder(requireActivity());
//        dlg.setView(dialogView);
//        dlg.setPositiveButton("확인", null);
//        dlg.show();

//        getSupportActionBar().setDisplayHomeAsUpEnabled(true); //툴바 뒤로가기

        listView = view.findViewById(R.id.chall_list);
        data = new ArrayList<>();
        data.add("1일차");
        data.add("2일차");
        data.add("3일차");
        data.add("4일차");
        data.add("5일차");
        data.add("6일차");
        data.add("7일차");
        data.add("8일차");

        adapter = new CustomAdapter(requireActivity(), R.layout.chal_listview, data);
        listView.setAdapter(adapter);
        setListViewHeightBasedOnChildren(listView);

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
