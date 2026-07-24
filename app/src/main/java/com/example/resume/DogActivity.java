package com.example.resume;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.app.DatePickerDialog;
import android.content.DialogInterface;
import android.database.Cursor;
import android.os.Bundle;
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

public class DogActivity extends AppCompatActivity {
    Spinner spinndose;

    EditText edittdate;
    Button boadddose,bonupdatedose;
    ListView listd;
    DatePickerDialog pickerDialog;
    int ID=0;
    MyDBHelper myDBHelper;
    ArrayList doselist=new ArrayList();
    ArrayAdapter arrayAdapter2;
    private ArrayList<String> arrayListID;   private String animalName;
    String[] dose = {"Select Dose...", "Bupivacaine", "Lidocaine","Mepivacaine","Fosfomycin","Spectinomycin"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dog);

        spinndose=findViewById(R.id.spinndose);
        edittdate=findViewById(R.id.edittdate);
        boadddose=findViewById(R.id.boadddose);
        bonupdatedose=findViewById(R.id.bonupdatedose);
        listd=findViewById(R.id.listd);

        arrayAdapter2=new ArrayAdapter(DogActivity.this, android.R.layout.simple_spinner_dropdown_item,dose);
        spinndose.setAdapter(arrayAdapter2);

        myDBHelper=new MyDBHelper(this);
        boadddose.setVisibility(View.VISIBLE);
        bonupdatedose.setVisibility(View.INVISIBLE);        animalName = getIntent().getExtras().getString("AnimalID");

        loadList();

        edittdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                final Calendar c = Calendar.getInstance();
                int mYear = c.get(Calendar.YEAR);// current year
                int mMonth = c.get(Calendar.MONTH);// current month
                int mDay = c.get(Calendar.DAY_OF_MONTH);// current day

                //date picker dialog
                pickerDialog = new DatePickerDialog(DogActivity.this, new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                       edittdate.setText(dayOfMonth + "/" + (month + 1) + "/" + year);

                    }
                }, mYear, mMonth, mDay);
                pickerDialog.show();
            }
        });
/*
        boadddose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String dose1 = spinndose.getSelectedItem().toString();
                String date1 =edittdate.getText().toString();

                if (dose1.length()>0 && date1.length()>0)
                {
                    if (myDBHelper.insertContact(dose1,date1))
                    {
                        Toast.makeText(DogActivity.this, "Added Succesfully", Toast.LENGTH_SHORT).show();
                        loadList();
                    }
                }
                else
                {
                    Toast.makeText(DogActivity.this, "Please Enter Dose&Date", Toast.LENGTH_SHORT).show();
                }
            }
        });*/

        bonupdatedose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String dose1=spinndose.getSelectedItem().toString();
                String date1=edittdate.getText().toString();

                if (myDBHelper.updateContact(ID,dose1,dose1,date1))
                {
                    Toast.makeText(DogActivity.this, "Updated Succesfully", Toast.LENGTH_SHORT).show();
                    loadList();
                }
            }
        });

        listd.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                ID =Integer.parseInt(doselist.get(position).toString());

               boadddose.setVisibility(View.INVISIBLE);
                bonupdatedose.setVisibility(View.VISIBLE);

               /* ArrayList<String> doselist = myDBHelper.getData(ID);

               spinndose.setSelection(0);
                edittdate.setText(doselist.get(1));*/
            }
        });

        /*listd.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                ID=Integer.parseInt(doselist.get(position).toString());
                callDialog(ID);
                return true;
            }
        });*/
    }

    private void callDialog(String id) {
        AlertDialog.Builder builder=new AlertDialog.Builder(this);
        builder.setTitle("Confirmation !!");
        builder.setMessage("Are you sure you want to delete this Dose?");

        builder.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                if (myDBHelper.deleteContact(Integer.parseInt(String.valueOf(id))))
                {
                    Toast.makeText(DogActivity.this, "Deleted Succesfully", Toast.LENGTH_SHORT).show();
                    loadList();
                }

            }
        });
        builder.setNegativeButton("No", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {

            }
        });
        AlertDialog alertDialog=builder.create();
        alertDialog.show();
    }

    @SuppressLint("Range")
    private void loadList() {
        doselist=myDBHelper.getAllContactsId();
        ArrayList<String> arrayListDose=new ArrayList<>();
       ArrayList<String> arrayListType=new ArrayList<>();
        ArrayList<String> arrayListDate=new ArrayList<>();
        ArrayList<String>arrayListID=new ArrayList<>();



        Cursor cursor1=myDBHelper.getAllData(animalName);
        cursor1.moveToFirst();

        while (cursor1.isAfterLast()==false)
        {
            arrayListID.add(cursor1.getString(cursor1.getColumnIndex(MyDBHelper.COLUMN_ID)));
            arrayListDose.add(cursor1.getString(cursor1.getColumnIndex(MyDBHelper.COLUMN_NAME)));
            arrayListDate.add(cursor1.getString(cursor1.getColumnIndex(MyDBHelper.COLUMN_DATE)));
            cursor1.moveToNext();
        }
        CustomAdapter customAdapter4=new CustomAdapter(DogActivity.this,doselist,arrayListID,arrayListDose,arrayListType,arrayListDate);
        listd.setAdapter(customAdapter4);
        customAdapter4.onclick(new List() {
            @Override
            public void OnClick(int position, String text, Object obj) {
                String id=(String) obj;
                callDialog(id);
            }
        });

        boadddose.setVisibility(View.VISIBLE);
        bonupdatedose.setVisibility(View.INVISIBLE);
        spinndose.getSelectedItem();
        edittdate.setText("");
    }
}