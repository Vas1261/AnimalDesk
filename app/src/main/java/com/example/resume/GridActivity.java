package com.example.resume;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.TextView;

public class GridActivity extends AppCompatActivity {
    TextView welcome,textanimal,textdoctor;
    ImageView anim,doct;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_grid);


        welcome=findViewById(R.id.welcome);
        textanimal=findViewById(R.id.textanimal);
        textdoctor=findViewById(R.id.textdoctor);
        anim=findViewById(R.id.anim);
        doct=findViewById(R.id.doct);

        anim.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(GridActivity.this,RecyclerActivity.class);
                startActivity(intent);
            }
        });

        doct.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(GridActivity.this,ListActivity.class);
                startActivity(intent);
            }
        });

    }
}