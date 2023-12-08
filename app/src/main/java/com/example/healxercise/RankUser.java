package com.example.healxercise;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.util.Base64;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;

import de.hdodenhof.circleimageview.CircleImageView;

public class RankUser extends AppCompatActivity {
    private ListView listView;
    private MylistAdapter ladapter;
    static String[][] array;
    Bitmap[] image;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.ranking_user);

        listView = findViewById(R.id.listView1);
        TextView title = findViewById(R.id.toolbar_title);
        ImageButton exitBtn = findViewById(R.id.toolbar_exit);
        title.setText("유저랭킹");

//
//        array = new String[3][10];
//        image = new Bitmap[10];


        ArrayList<String> dataList = new ArrayList<>();

        dataList.add("1등,King,3000p");
        dataList.add("2등,soy,2323p");
        dataList.add("3등,Jaewon,1123p");
        dataList.add("4등,이재원_K,923p");
        dataList.add("5등,super,911p");
        dataList.add("6등,치치치,813p");
        dataList.add("7등,3대500파운드,723p");
        dataList.add("8등,kkk,663p");
        dataList.add("9등,hyuna,523p");
        dataList.add("10등,asdasd,123p");


        ladapter = new MylistAdapter(dataList);
        listView.setAdapter(ladapter);

        // list 데이터 값 넣기

        exitBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }

    public Bitmap blobToBitmap(String blobString) {
        byte[] imageBytes = Base64.decode(blobString, Base64.DEFAULT);
        Bitmap bitmap = BitmapFactory.decodeByteArray(imageBytes, 0, imageBytes.length);
        return bitmap;
    }

    private class MylistAdapter extends BaseAdapter {
        private ArrayList<String> dataList;

        public MylistAdapter(ArrayList<String> dataList) {
            this.dataList = dataList;
        }

        @Override
        public int getCount() {
            return dataList.size();
        }

        @Override
        public Object getItem(int position) {
            return dataList.get(position);
        }

        @Override
        public long getItemId(int position) {
            return position;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                LayoutInflater inflater = (LayoutInflater) getSystemService(Context.LAYOUT_INFLATER_SERVICE);
                convertView = inflater.inflate(R.layout.rankcustomlist, parent, false);
            }

            String item = dataList.get(position);
            String[] items = item.split(",");

            TextView rank = convertView.findViewById(R.id.rank);
            ImageView rankimage = convertView.findViewById(R.id.rankimage);
            TextView rankname = convertView.findViewById(R.id.rankname);
            TextView rankpoint = convertView.findViewById(R.id.rankpoint);

            rank.setText(items[0]);
            rankname.setText(items[1]);
            rankpoint.setText(items[2]);

            //rankimage.setImageBitmap(image[position]);

            return convertView;
        }
    }

}
