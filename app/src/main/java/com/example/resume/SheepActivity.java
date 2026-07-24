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

import com.example.resume.Adapter.CustomAdapter1;

import java.util.ArrayList;
import java.util.Calendar;

@SuppressLint("Range")
public class SheepActivity extends AppCompatActivity {

     ListView listdose ;
    Spinner spinnerdose2;
    EditText editdate2;
    Button btadddose,btupdatedose;
    DatePickerDialog pickerDialog;
    int ID=0;
    MyDBHelper myDBHelper;
    ArrayList doselist=new ArrayList();
    ArrayAdapter arrayAdapter2;
    private ArrayList<String> arrayListID;   private String animalName;
    String[] dose = {"Select Dose...", "Florphenicol", "Difloxacin HCL","Spectinomycin","Fosfomycin","Oxolinic acid"};



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sheep);

        listdose=findViewById(R.id.listdose);
        spinnerdose2=findViewById(R.id.spinnerdose2);
        editdate2=findViewById(R.id.editdate2);
        btadddose=findViewById(R.id.btadddose);
        btupdatedose=findViewById(R.id.btupdatedose);

        arrayAdapter2=new ArrayAdapter(SheepActivity.this, android.R.layout.simple_spinner_dropdown_item,dose);
        spinnerdose2.setAdapter(arrayAdapter2);


        myDBHelper=new MyDBHelper(this);
       btadddose.setVisibility(View.VISIBLE);
       btupdatedose.setVisibility(View.INVISIBLE);        animalName = getIntent().getExtras().getString("AnimalID");

        loadList();

      editdate2.setOnClickListener(new View.OnClickListener() {
          @Override
          public void onClick(View v) {
              final Calendar c = Calendar.getInstance();
              int mYear = c.get(Calendar.YEAR);// current year
              int mMonth = c.get(Calendar.MONTH);// current month
              int mDay = c.get(Calendar.DAY_OF_MONTH);// current day

              //date picker dialog
              pickerDialog = new DatePickerDialog(SheepActivity.this, new DatePickerDialog.OnDateSetListener() {
                  @Override
                  public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                      editdate2.setText(dayOfMonth + "/" + (month + 1) + "/" + year);

                  }
              }, mYear, mMonth, mDay);
              pickerDialog.show();
          }
      });

     /* btadddose.setOnClickListener(new View.OnClickListener() {
          @Override
          public void onClick(View v) {

              String dose1 = spinnerdose2.getSelectedItem().toString();
              String date1 =editdate2.getText().toString();

              if (dose1.length()>0 && date1.length()>0)
              {
                  if (myDBHelper.insertContact(dose1,date1))
                  {
                      Toast.makeText(SheepActivity.this, "Added Succesfully", Toast.LENGTH_SHORT).show();
                      loadList();
                  }
              }
              else
              {
                  Toast.makeText(SheepActivity.this, "Please Enter Dose&Date", Toast.LENGTH_SHORT).show();
              }

          }
      });*/

      btupdatedose.setOnClickListener(new View.OnClickListener() {
          @Override
          public void onClick(View v) {
              String dose1=spinnerdose2.getSelectedItem().toString();
              String date1=editdate2.getText().toString();

              if (myDBHelper.updateContact(ID,dose1,dose1,date1))
              {
                  Toast.makeText(SheepActivity.this, "Updated Succesfully", Toast.LENGTH_SHORT).show();
                  loadList();
              }

          }
      });

    /*  listdose.setOnItemClickListener(new AdapterView.OnItemClickListener() {
          @Override
          public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
              ID =Integer.parseInt(doselist.get(position).toString());

              btadddose.setVisibility(View.INVISIBLE);
              btupdatedose.setVisibility(View.VISIBLE);

              ArrayList<String> doselist = myDBHelper.getData(ID);

              spinnerdose2.setSelection(0);
              editdate2.setText(doselist.get(1));


          }
      });
*/
     /* listdose.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
          @Override
          public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
              ID=Integer.parseInt(doselist.get(position).toString());
              callDialog(ID);
              return true;
          }
      });*/





    }



    private void callDialog(String id)
    {
        AlertDialog.Builder builder=new AlertDialog.Builder(this);
        builder.setTitle("Confirmation !!");
        builder.setMessage("Are you sure you want to delete this Dose?");

        builder.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                if (myDBHelper.deleteContact(Integer.parseInt(String.valueOf(id))))
                {
                    Toast.makeText(SheepActivity.this, "Deleted Succesfully", Toast.LENGTH_SHORT).show();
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


    private void loadList() {

        doselist=myDBHelper.getAllContactsId();
        ArrayList<String> arrayListDose1=new ArrayList<>();
        ArrayList<String> arrayListDate1=new ArrayList<>();
        ArrayList<String>arrayListID1=new ArrayList<>();


        Cursor cursor1=myDBHelper.getAllData(animalName);
        cursor1.moveToFirst();

        while (cursor1.isAfterLast()==false)
        {
            arrayListID1.add(cursor1.getString(cursor1.getColumnIndex(MyDBHelper.COLUMN_ID)));
            arrayListDose1.add(cursor1.getString(cursor1.getColumnIndex(MyDBHelper.COLUMN_NAME)));
            arrayListDate1.add(cursor1.getString(cursor1.getColumnIndex(MyDBHelper.COLUMN_DATE)));
            cursor1.moveToNext();
        }
        CustomAdapter1 customAdapter1= new CustomAdapter1(SheepActivity.this,doselist,arrayListID1,arrayListDose1,arrayListDate1);
        listdose.setAdapter(customAdapter1);
        customAdapter1.onclick(new List() {
            @Override
            public void OnClick(int position, String text, Object obj) {
                String id = (String) obj;
                callDialog(id);
            }
        });
        btadddose.setVisibility(View.VISIBLE);
        btupdatedose.setVisibility(View.INVISIBLE);
        spinnerdose2.getSelectedItem();
        editdate2.setText("");

    }




}