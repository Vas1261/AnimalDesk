package com.example.resume;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;

import java.util.ArrayList;
import java.util.List;

public class RecyclerActivity extends AppCompatActivity {
    RecyclerView recycler;
    List<Animal>Animallist;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recycler);
       AnimalApp.getMyDBHelper();
        recycler=findViewById(R.id.recycler);

        LinearLayoutManager linearLayoutManager=new LinearLayoutManager(getApplicationContext());
        recycler.setLayoutManager(linearLayoutManager);


        Animallist=new ArrayList<Animal>();
        Animallist.add(new Animal(1,"Parrot",R.drawable.par));
        Animallist.add(new Animal(1,"Sheep",R.drawable.sheep));
        Animallist.add(new Animal(1,"Cow   ",R.drawable.cow2));
        Animallist.add(new Animal(1,"Cat     ",R.drawable.cattt));
        Animallist.add(new Animal(1,"Dog    ",R.drawable.dogg));



        recycler.setAdapter(new AnimalAdapter(getApplicationContext(),Animallist));
    }
}