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
import android.widget.Toast;

import java.util.ArrayList;
import java.util.Calendar;

public class CowActivity extends AppCompatActivity {

    ListView list;
    Button badddose,bupdatedose;
    EditText eddate;
    Spinner spdose;
    DatePickerDialog pickerDialog;
    int ID=0;
    MyDBHelper myDBHelper;
    ArrayList doselist=new ArrayList();
    ArrayAdapter arrayAdapter2;
    private ArrayList<String> arrayListID;   private String animalName;
    String[] dose = {"Select Dose...", "Flumequine", "Amoxycillin","Florfenicol","Erytromycin","Dexmedetomidine"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cow);

        list=findViewById(R.id.list);
        badddose=findViewById(R.id.badddose);
        bupdatedose=findViewById(R.id.bupdatedose);
        eddate=findViewById(R.id.eddate);
        spdose=findViewById(R.id.spdose);

        arrayAdapter2=new ArrayAdapter(CowActivity.this, android.R.layout.simple_spinner_dropdown_item,dose);
        spdose.setAdapter(arrayAdapter2);

        myDBHelper=new MyDBHelper(this);
        badddose.setVisibility(View.VISIBLE);
        bupdatedose.setVisibility(View.INVISIBLE);        animalName = getIntent().getExtras().getString("AnimalID");

        loadList();

       eddate.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View v) {
               final Calendar c = Calendar.getInstance();
               int mYear = c.get(Calendar.YEAR);// current year
               int mMonth = c.get(Calendar.MONTH);// current month
               int mDay = c.get(Calendar.DAY_OF_MONTH);// current day

               //date picker dialog
               pickerDialog = new DatePickerDialog(CowActivity.this, new DatePickerDialog.OnDateSetListener() {
                   @Override
                   public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                       eddate.setText(dayOfMonth + "/" + (month + 1) + "/" + year);

                   }
               }, mYear, mMonth, mDay);
               pickerDialog.show();
           }
       });

      /* badddose.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View v) {
               String dose1 = spdose.getSelectedItem().toString();
               String date1 =eddate.getText().toString();

               if (dose1.length()>0 && date1.length()>0)
               {
                   if (myDBHelper.insertContact(dose1,date1))
                   {
                       Toast.makeText(CowActivity.this, "Added Succesfully", Toast.LENGTH_SHORT).show();
                       loadList();
                   }
               }
               else
               {
                   Toast.makeText(CowActivity.this, "Please Enter Dose&Date", Toast.LENGTH_SHORT).show();
               }
           }
       });*/

       bupdatedose.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View v) {
               String dose1=spdose.getSelectedItem().toString();
               String date1=eddate.getText().toString();

               if (myDBHelper.updateContact(ID,dose1,dose1,date1))
               {
                   Toast.makeText(CowActivity.this, "Updated Succesfully", Toast.LENGTH_SHORT).show();
                   loadList();
               }
           }
       });

       list.setOnItemClickListener(new AdapterView.OnItemClickListener() {
           @Override
           public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
               ID =Integer.parseInt(doselist.get(position).toString());

               badddose.setVisibility(View.INVISIBLE);
               bupdatedose.setVisibility(View.VISIBLE);

             //  ArrayList<String> doselist = myDBHelper.getData(ID);

               spdose.setSelection(0);
              // eddate.setText(doselist.get(1));
           }
       });

      /* list.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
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
                    Toast.makeText(CowActivity.this, "Deleted Succesfully", Toast.LENGTH_SHORT).show();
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
    private void loadList()
    {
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
            arrayListType.add(cursor1.getString(cursor1.getColumnIndex(MyDBHelper.TABLE_DOSE)));

            arrayListDose.add(cursor1.getString(cursor1.getColumnIndex(MyDBHelper.COLUMN_NAME)));
            arrayListDate.add(cursor1.getString(cursor1.getColumnIndex(MyDBHelper.COLUMN_DATE)));
            cursor1.moveToNext();
        }
        CustomAdapter customAdapter=new CustomAdapter(CowActivity.this,doselist,arrayListID,arrayListType,arrayListDose,arrayListDate);
        list.setAdapter(customAdapter);
        customAdapter.onclick(new List() {
            @Override
            public void OnClick(int position, String text, Object obj) {
                String id=(String) obj;
                callDialog(id);

            }
        });

        badddose.setVisibility(View.VISIBLE);
        bupdatedose.setVisibility(View.INVISIBLE);
        spdose.getSelectedItem();
        eddate.setText("");
    }


}