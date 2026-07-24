package com.example.resume;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.app.DatePickerDialog;
import android.content.DialogInterface;
import android.database.Cursor;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;

public class CatActivity extends AppCompatActivity {
    Spinner sdose;
    EditText edate,eanimal;
    Button adddose, updatedose;
    ListView Listv;
    DatePickerDialog pickerDialog;
    int ID = 0;
   // TextView textViewanimal;
   ArrayList doselist=new ArrayList();
    MyDBHelper myDBHelper;

    ArrayAdapter arrayAdapter2;
    private ArrayList<String> arrayListID;
    private String animalName;
    String[] dose = {"Select Dose...", "Medetomidine", "Xylazine", "Bupivacaine", "Lidocaine", "Mepivacaine"};
    String[] dosee={"Select Animal...","Parrot 1","Parrot 2","Parrot 3","Parrot 4"};
    String[] dparrot={"Select Animal...","Parrot 1","Parrot 2","Parrot 3","Parrot 4"};
    String[] dsheep={"Select Animal...","Sheep 1","Sheep 2","Sheep","Sheep 4"};
    String[] dcow={"Select Animal...","Cow 1","Cow 2","Cow 3","Cow 4"};
    String[] dcat={"Select Animal...","Cat 1","Cat 2","Cat 3","Cat 4"};
    String[] ddog={"Select Animal...","Dog 1","Dog 2","Dog 3","Dog 4"};



    @Override
    protected void onResume() {
        super.onResume();
        loadList();
    }

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cat);
        myDBHelper = AnimalApp.getMyDBHelper();
        sdose = findViewById(R.id.sdose);
        eanimal=findViewById(R.id.eanimal);
        edate = findViewById(R.id.edate);
        adddose = findViewById(R.id.adddose);
        updatedose = findViewById(R.id.updatedose);
        Listv = findViewById(R.id.Listv);
        //textViewanimal = findViewById(R.id.textViewanimal);


        arrayAdapter2 = new ArrayAdapter(CatActivity.this, android.R.layout.simple_spinner_dropdown_item, dose);
        sdose.setAdapter(arrayAdapter2);


        adddose.setVisibility(View.VISIBLE);
        updatedose.setVisibility(View.INVISIBLE);
        animalName = getIntent().getExtras().getString("AnimalID");
        loadList();

        edate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                final Calendar c = Calendar.getInstance();
                int mYear = c.get(Calendar.YEAR);// current year
                int mMonth = c.get(Calendar.MONTH);// current month
                int mDay = c.get(Calendar.DAY_OF_MONTH);// current day

                //date picker dialog
                pickerDialog = new DatePickerDialog(CatActivity.this, new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                        edate.setText(dayOfMonth + "/" + (month + 1) + "/" + year);

                    }
                }, mYear, mMonth, mDay);
                pickerDialog.show();
            }
        });

        adddose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String dose1 = sdose.getSelectedItem().toString();
                String danimal = eanimal.getText().toString();
                String date1 = edate.getText().toString();


                if (dose1.length()>0 && danimal.length()>0 && date1.length()>0) {

                    if (myDBHelper.insertContact( danimal,dose1, date1, animalName)) {
                            Toast.makeText(CatActivity.this, "Added Succesfully", Toast.LENGTH_SHORT).show();
                            loadList();
                        } else {
                            Toast.makeText(CatActivity.this, "Please Enter Dose&Date", Toast.LENGTH_SHORT).show();
                        }

                }
            }

        });

        updatedose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String dose1 = sdose.getSelectedItem().toString();
                String danimal= eanimal.getText().toString();
                String date1 = edate.getText().toString();

                if (myDBHelper.updateContact(ID, dose1,danimal, date1)) {
                    Toast.makeText(CatActivity.this, "Updated Succesfully", Toast.LENGTH_SHORT).show();
                    loadList();
                }
            }
        });

        Listv.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
              //  ArrayList<String> doselist = null;
               ID = Integer.parseInt(doselist.get(position).toString());

                adddose.setVisibility(View.INVISIBLE);
                updatedose.setVisibility(View.VISIBLE);
             doselist = myDBHelper.getData(ID);
//                Log.d("AXE", "datapass:" + myDBHelper.getData(animalName));

                sdose.setSelection(0);
                //eanimal.setText(1);
               // edate.setText(2);
            }
        });

       /* Listv.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                ID=Integer.parseInt(doselist.get(position).toString());
                callDialog(ID);
                return true;
            }
        });*/
    }

    private void callDialog(String id) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Confirmation !!");
        builder.setMessage("Are you sure you want to delete this Dose?");

        builder.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                if (myDBHelper.deleteContact(Integer.parseInt(String.valueOf(id)))) {
                    Toast.makeText(CatActivity.this, "Deleted Succesfully", Toast.LENGTH_SHORT).show();
                    loadList();
                }

            }
        });
        builder.setNegativeButton("No", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {

            }
        });
        AlertDialog alertDialog = builder.create();
        alertDialog.show();
    }

    @SuppressLint("Range")
    private Object loadList() {
        doselist = myDBHelper.getAllContactsId(animalName);
        ArrayList<String> arrayListDose = new ArrayList<>();
        ArrayList<String> arrayListType=new ArrayList<>();
        ArrayList<String> arrayListDate = new ArrayList<>();
        ArrayList<String> arrayListID = new ArrayList<>();


        Cursor cursor1 = myDBHelper.getAllData(animalName);
        cursor1.moveToFirst();

        while (cursor1.isAfterLast() == false) {
            arrayListID.add(cursor1.getString(cursor1.getColumnIndex(MyDBHelper.COLUMN_ID)));
            arrayListType.add(cursor1.getString(cursor1.getColumnIndex(MyDBHelper.COLUMN_DOSE)));
            arrayListDose.add(cursor1.getString(cursor1.getColumnIndex(MyDBHelper.COLUMN_NAME)));
            arrayListDate.add(cursor1.getString(cursor1.getColumnIndex(MyDBHelper.COLUMN_DATE)));
            cursor1.moveToNext();
        }
        CustomAdapter customAdapter3 = new CustomAdapter(CatActivity.this, doselist, arrayListID, arrayListType,arrayListDose, arrayListDate);
        Listv.setAdapter(customAdapter3);
        customAdapter3.onclick(new List() {
            @Override
            public void OnClick(int position, String text, Object obj) {
                String id = (String) obj;
                callDialog(id);

            }
        });

        adddose.setVisibility(View.VISIBLE);
        updatedose.setVisibility(View.INVISIBLE);
        sdose.getSelectedItem();
        eanimal.setText("");
        edate.setText("");
        return null;
    }
    @SuppressLint("MissingSuperCall")
    @Override
    protected void onDestroy() {
       // loadList();
       super.onDestroy();
        Listv.setAdapter(null);
    }
}
