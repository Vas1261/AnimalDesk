package com.example.resume.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.resume.CustomAdapter;
import com.example.resume.List;
import com.example.resume.MyDBHelper;
import com.example.resume.R;
import com.example.resume.model;

import java.util.ArrayList;

public class CustomAdapter1 extends BaseAdapter {
    ArrayList<String> doselist;
    Context applicationContext;
    ArrayList<String> arrayListID1;
    ArrayList<String> arrayListDose1;
    ArrayList<String> arrayListDate1;






    //private final String[] pname;
    private LayoutInflater inflater=null;
    MyDBHelper myDBHelper;
    private int ID=0;
    private CustomAdapter items;
    model md;
    private List listener;

    public  void onclick(List listener)
    {
        this.listener=listener;
    }

    public CustomAdapter1(Context applicationContext, ArrayList doselist, ArrayList<String> arrayListID, ArrayList<String> arrayListDose, ArrayList<String> arrayListDate ) {
        this.arrayListID1 = arrayListID;
        this.arrayListDose1 = arrayListDose;
        this.arrayListDate1 = arrayListDate;
        this.doselist=doselist;
        this.applicationContext = applicationContext;

        inflater=(LayoutInflater) applicationContext.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
    }

    @Override
    public int getCount() {
        return arrayListDose1.size();
    }

    @Override
    public Object getItem(int position) {
        return position;
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        CustomAdapter1.Holder holder=new CustomAdapter1.Holder();
        View view=inflater.inflate(R.layout.list_item,null);



        holder.tvId=view.findViewById(R.id.textViewID);
        holder.tvdose=view.findViewById(R.id.textViewDose);
        holder.tvdate=view.findViewById(R.id.textViewDate);
        holder.tvimage=view.findViewById(R.id.delete);



        holder.tvId.setText(arrayListID1.get(position));
        holder.tvdose.setText(arrayListDose1.get(position));
        holder.tvdate.setText(arrayListDate1.get(position));
        holder.tvimage.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {

                listener.OnClick(position,"DELETE",doselist.get(position));

            }
        });

        return view;
    }




    private class Holder {
        TextView tvId,tvdose,tvdate;
        ImageView tvimage;
    }


}


