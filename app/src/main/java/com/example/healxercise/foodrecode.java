package com.example.healxercise;

import static com.example.healxercise.Recode.selectday;
import static com.example.healxercise.Recode.selectmonth;
import static com.example.healxercise.Recode.selectyear;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;


public class foodrecode extends AppCompatActivity {
    ImageView foodimg;
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.foodrecord);

        TextView todaydate = (TextView) findViewById(R.id.today);

        todaydate.setText(Integer.toString(selectyear)+"."+Integer.toString(selectmonth)+"."+Integer.toString(selectday));

        RadioGroup time = (RadioGroup) findViewById(R.id.time);

        Button imgup = (Button) findViewById(R.id.imgup);
        foodimg = (ImageView) findViewById(R.id.foodimg);

        final ArrayList<String> midList = new ArrayList<String>();
        ListView foodlist = (ListView) findViewById(R.id.foodlist);

        final ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1,midList);
        foodlist.setAdapter(adapter);

        final EditText foodadd = (EditText) findViewById(R.id.foodadd);
        Button addbtn = (Button) findViewById(R.id.addbtn);

        Button foodrecordbtn = (Button) findViewById(R.id.foodrecordbtn);

        time.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                switch (checkedId){
                    case R.id.breakfast:
                        Toast.makeText(getApplicationContext(), "아침 선택", Toast.LENGTH_SHORT).show();
                        break;
                    case R.id.lunch:
                        Toast.makeText(getApplicationContext(), "점심 선택", Toast.LENGTH_SHORT).show();
                        break;
                    case R.id.dinner:
                        Toast.makeText(getApplicationContext(), "저녁 선택", Toast.LENGTH_SHORT).show();
                        break;
                    case R.id.etc:
                        Toast.makeText(getApplicationContext(), "기타 선택", Toast.LENGTH_SHORT).show();
                        break;
                }
            }
        });


        imgup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_PICK);
                intent.setType("image/*");
                startActivityForResult(intent, 1);
            }
        });

        addbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                midList.add(foodadd.getText().toString());
                adapter.notifyDataSetChanged();
                foodadd.setText("");
            }
        });

        foodlist.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                AlertDialog.Builder dlg = new AlertDialog.Builder(foodrecode.this);
                dlg.setTitle("항목 삭제");
                dlg.setMessage("식단을 삭제하시겠습니까?");
                dlg.setPositiveButton("확인", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        midList.remove(position);
                        adapter.notifyDataSetChanged();
                    }
                });
                dlg.setNegativeButton("취소",null);
                dlg.show();
                return false;
            }
        });

        foodrecordbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder dlg = new AlertDialog.Builder(foodrecode.this);
                dlg.setTitle("식단 등록");
                dlg.setMessage("식단을 등록하시겠습니까?");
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
    }
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        switch(requestCode) {
            case 1:
                if (resultCode == RESULT_OK) {
                    Uri uri;
                    uri = data.getData();
                    foodimg.setImageURI(uri);
                }
                break;
        }
    }
}
