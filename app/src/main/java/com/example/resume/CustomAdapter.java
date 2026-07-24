package com.example.resume;

import static java.lang.Integer.parseInt;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;

public class CustomAdapter extends BaseAdapter {
     ArrayList<String> doselist;
     Context applicationContext;
    ArrayList<String> arrayListID;
    ArrayList<String> arrayListType;
    ArrayList<String> arrayListDose;
    ArrayList<String> arrayListDate;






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

    public CustomAdapter(Context applicationContext, ArrayList doselist, ArrayList<String> arrayListID, ArrayList<String> arrayListType, ArrayList<String> arrayListDose, ArrayList<String> arrayListDate ) {
        this.arrayListID = arrayListID;
        this.arrayListType=arrayListType;
        this.arrayListDose = arrayListDose;
        this.arrayListDate = arrayListDate;
        this.doselist=doselist;
        this.applicationContext = applicationContext;

        inflater=(LayoutInflater) applicationContext.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
    }

    @Override
    public int getCount() {
        return arrayListDose.size();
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

        Holder holder=new Holder();
        View view=inflater.inflate(R.layout.list_item,null);



        holder.tvId=view.findViewById(R.id.textViewID);
        holder.tvType=view.findViewById(R.id.textViewType);
        holder.tvdose=view.findViewById(R.id.textViewDose);
        holder.tvdate=view.findViewById(R.id.textViewDate);
        holder.tvimage=view.findViewById(R.id.delete);



        holder.tvId.setText(arrayListID.get(position));
        holder.tvType.setText(arrayListType.get(position));
        holder.tvdose.setText(arrayListDose.get(position));
        holder.tvdate.setText(arrayListDate.get(position));
        holder.tvimage.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {

                listener.OnClick(position,"DELETE",doselist.get(position));

            }
        });
        return view;
    }




    private class Holder {
        TextView tvId,tvType,tvdose,tvdate;
        ImageView tvimage;
    }


}


