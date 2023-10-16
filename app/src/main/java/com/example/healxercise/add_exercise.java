package com.example.healxercise;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import java.util.ArrayList;

public class add_exercise extends AppCompatActivity {

    private ArrayList<DataItem> itemList;
    private CustomAdapter adapter;
    private Switch switchFilter;
    private Button addition;
    private ImageButton back;

    protected void onPostCreate(Bundle savedInstanceState) {
        super.onPostCreate(savedInstanceState);
        setContentView(R.layout.add_exercise);

        final String[] matchigtime = {"하체", "등", "가슴", "팔", "복근", "어깨", "기타"};

        Button addbtn2 = findViewById(R.id.addbtn2);
        Spinner spinner = findViewById(R.id.spinner1);
        switchFilter = findViewById(R.id.switch1);
        addition = findViewById(R.id.addition);
        back = findViewById(R.id.backbtn);


        itemList = new ArrayList<>();
        itemList.add(new DataItem("Squat"));
        itemList.add(new DataItem("Leg Press"));

        ListView listView = findViewById(R.id.listView1);

        adapter = new CustomAdapter(this, itemList);
        listView.setAdapter(adapter);

        ArrayAdapter<String> s_adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, matchigtime);
        spinner.setAdapter(s_adapter);

        listView.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                AlertDialog.Builder dlg = new AlertDialog.Builder(add_exercise.this);
                dlg.setTitle("항목 삭제");
                dlg.setMessage("식단을 삭제하시겠습니까?");
                dlg.setPositiveButton("확인", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        itemList.remove(position);
                        adapter.notifyDataSetChanged();
                    }
                });
                dlg.setNegativeButton("취소",null);
                dlg.show();
                return false;
            }
        });
        switchFilter.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                ArrayList<DataItem> filteredItems = new ArrayList<>();

                if (isChecked) {
                    for (DataItem item : itemList) {
                        if (item.isLiked()) {
                            filteredItems.add(item);
                        }
                    }
                } else {
                    filteredItems.addAll(itemList);
                }

                adapter = new CustomAdapter(add_exercise.this, filteredItems);
                listView.setAdapter(adapter);
            }
        });

        addition.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder dlg = new AlertDialog.Builder(add_exercise.this);
                dlg.setTitle("운동 항목 등록");
                View dialogView = View.inflate(add_exercise.this, R.layout.addexercise_dialog, null);
                dlg.setView(dialogView);

                final EditText add_exer = dialogView.findViewById(R.id.add_exer);

                dlg.setPositiveButton("확인", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        String newItem = add_exer.getText().toString();

                        DataItem item = new DataItem(newItem);
                        itemList.add(item);
                        adapter.notifyDataSetChanged();

                        if (!switchFilter.isChecked()) {
                            adapter = new CustomAdapter(add_exercise.this, itemList);
                            listView.setAdapter(adapter);
                        }
                    }
                });
                dlg.setNegativeButton("취소", null);
                dlg.show();
            }
        });
        addbtn2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder dlg = new AlertDialog.Builder(add_exercise.this);
                dlg.setTitle("운동 등록");
                dlg.setMessage("운동을 등록하시겠습니까?");
                dlg.setPositiveButton("확인", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        finish();
                    }
                });
                dlg.setNegativeButton("취소",null);
                dlg.show();
            }
        });
        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    public class CustomAdapter extends BaseAdapter {

        private Context context;
        private ArrayList<DataItem> itemList;

        public CustomAdapter(Context context, ArrayList<DataItem> itemList) {
            this.context = context;
            this.itemList = itemList;
        }

        @Override
        public int getCount() {
            return itemList.size();
        }

        @Override
        public Object getItem(int position) {
            return itemList.get(position);
        }

        @Override
        public long getItemId(int position) {
            return position;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            ViewHolder holder;

            if (convertView == null) {
                LayoutInflater inflater = LayoutInflater.from(context);
                convertView = inflater.inflate(R.layout.listview2, null);

                holder = new ViewHolder();
                holder.nameTextView = convertView.findViewById(R.id.name1);
                holder.imageView = convertView.findViewById(R.id.like);
                holder.image_exer = convertView.findViewById(R.id.image_exer);
                holder.description = convertView.findViewById(R.id.description);

                convertView.setTag(holder);
            } else {
                holder = (ViewHolder) convertView.getTag();
            }

            DataItem item = itemList.get(position);
            holder.nameTextView.setText(item.getName());
            holder.nameTextView.setTooltipText("클릭시 ");
            holder.nameTextView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    String title = holder.nameTextView.getText().toString();

                    AlertDialog.Builder dlg = new AlertDialog.Builder(add_exercise.this);
                    dlg.setTitle(title);
                    View dialogView = View.inflate(add_exercise.this, R.layout.exercise_dialog, null);
                    dlg.setView(dialogView);
                    dlg.setNegativeButton("닫기", null);
                    dlg.show();
                }
            });
            holder.image_exer.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    String title = holder.nameTextView.getText().toString();

                    AlertDialog.Builder dlg = new AlertDialog.Builder(add_exercise.this);
                    dlg.setTitle(title);
                    View dialogView = View.inflate(add_exercise.this, R.layout.exercise_dialog, null);
                    dlg.setView(dialogView);
                    dlg.setNegativeButton("닫기", null);
                    dlg.show();
                }
            });

            holder.imageView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (item.isLiked()) {
                        item.setLiked(false);
                        holder.imageView.setImageResource(R.drawable.heart_n);
                    } else {
                        item.setLiked(true);
                        holder.imageView.setImageResource(R.drawable.heart_y);
                    }
                }
            });

            if (item.isLiked()) {
                holder.imageView.setImageResource(R.drawable.heart_y);
            } else {
                holder.imageView.setImageResource(R.drawable.heart_n);
            }

            return convertView;
        }
    }

    private static class ViewHolder {
        TextView nameTextView;
        ImageView imageView;
        ImageButton image_exer;
        LinearLayout description;
    }

    public class DataItem {
        private String name;
        private boolean isLiked;

        public DataItem(String name) {
            this.name = name;
            this.isLiked = false;
        }

        public String getName() {
            return name;
        }

        public boolean isLiked() {
            return isLiked;
        }

        public void setLiked(boolean liked) {
            isLiked = liked;
        }
    }
}