package com.example.resume;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.app.DatePickerDialog;
import android.content.Context;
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

public class VacinationActivity extends AppCompatActivity {


     ListView listview;
    Spinner spinnerdose;
    EditText editdate;

    Context applicationcontext;
    DatePickerDialog datePickerDialog;
    Button btadd,btupdate;
    //ArrayList<String>doselist;
    // ArrayList doselist=new ArrayList();
     int ID=0;
     MyDBHelper myDBHelper1;
    ArrayAdapter arrayAdapter1;   private String animalName;
    String[] dose = {"Select Dose...", "Thiamphenicol", "Ciprofloxacine","Danofloxacine","Orbifloxacine","Ofloxacine"};
     ArrayList<String> arrayListID;




    /*public  boolean remove(int position) {
        doselist.remove(doselist.get(position));
        ID=Integer.parseInt(doselist.get(position).toString());
        callDialog(ID);
        return true;



    }
*/
   /* DatabaseReference databaseReference;
    FirebaseDatabase firebaseDatabase;*/



    @SuppressLint("Range")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vacination);

        listview=findViewById(R.id.listview);
        spinnerdose=findViewById(R.id.spinnerdose);
        editdate=findViewById(R.id.editdate);
        btadd=findViewById(R.id.btadd);
        btupdate=findViewById(R.id.btupdate);




        //spinnerdose.setOnItemSelectedListener((AdapterView.OnItemSelectedListener) getApplicationContext());
        arrayAdapter1=new ArrayAdapter(VacinationActivity.this, android.R.layout.simple_spinner_dropdown_item,dose);

       // arrayAdapter1.addAll(spinnerdose);
       // arrayAdapter1.add("Select Gender");
        spinnerdose.setAdapter(arrayAdapter1);

        // spinnerdose.setSelection(arrayAdapter1.getCount());






        myDBHelper1=new MyDBHelper(this);
        btadd.setVisibility(View.VISIBLE);
        btupdate.setVisibility(View.INVISIBLE);        animalName = getIntent().getExtras().getString("AnimalID");

        loadList();


       /* FirebaseDatabase db= FirebaseDatabase.getInstance();
        DatabaseReference node=db.getReference("Dose");*/

        editdate.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public void onClick(View v) {
                                        final Calendar c = Calendar.getInstance();
                                        int mYear = c.get(Calendar.YEAR);// current year
                                        int mMonth = c.get(Calendar.MONTH);// current month
                                        int mDay = c.get(Calendar.DAY_OF_MONTH);// current day

                                        //date picker dialog
                                        datePickerDialog = new DatePickerDialog(VacinationActivity.this, new DatePickerDialog.OnDateSetListener() {
                                            @Override
                                            public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                                               editdate.setText(dayOfMonth + "/" + (month + 1) + "/" + year);

                                            }
                                        }, mYear, mMonth, mDay);
                                        datePickerDialog.show();
                                    }
                                });






        btadd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String dose = spinnerdose.getSelectedItem().toString();
                String date =editdate.getText().toString();

              /*  if (dose.length()>0 && date.length()>0)
                {
                    if (myDBHelper1.insertContact(dose,date))
                    {
                        Toast.makeText(VacinationActivity.this, "Added Succesfully", Toast.LENGTH_SHORT).show();
                        loadList();
                    }
                }*/
               /* else
                {
                    Toast.makeText(VacinationActivity.this, "Please Enter Dose&Date", Toast.LENGTH_SHORT).show();
                }*/
            }


               /* if ()
                {
                    if (flor.isChecked())
                    {
                        doselist.add("Florphenicol");
                    }
                    if (thia.isChecked())
                    {
                        doselist.add("Thiamphenicol");
                    }
                    if (cipro.isChecked())
                    {
                        doselist.add("Ciprofloxacine");
                    }
                    if (danof.isChecked())
                    {
                        doselist.add("Danofloxacine");
                    }
                    if (orbif.isChecked())
                    {
                        doselist.add("Orbifloxacine");
                    }
                    if (oflox.isChecked())
                    {
                        doselist.add("Ofloxacine");
                    }
                    if (difflox.isChecked())
                    {
                        doselist.add("Difloxacin HCL");
                    }
                    if (spec.isChecked())
                    {
                        doselist.add("Spectinomycin");
                    }
                    if (fosfo.isChecked())
                    {
                        doselist.add("Fosfomycin");
                    }
                    if (oxol.isChecked())
                    {
                        doselist.add("Oxolinic acid");
                    }
                    if (flum.isChecked())
                    {
                        doselist.add("Flumequine");
                    }
                    if (amoxy.isChecked())
                    {
                        doselist.add("Amoxycillin");
                    }
                    if (florfe.isChecked())
                    {
                        doselist.add("Florfenicol");
                    }
                    if (erytro.isChecked())
                    {
                        doselist.add("Erytromycin");
                    }



                    Toast.makeText(VacinationActivity.this, "Added Successfully...", Toast.LENGTH_SHORT).show();
                    String id=firebaseDatabase.getReference().push().getKey();
                    Animal animal=new Animal(doselist);

                    firebaseDatabase.getReference().child("Dose").child(id).setValue(animal);
                    firebaseDatabase.getReference().child("Temple").child(id).child("Pujari").child(id).setValue(animal);

                    Toast.makeText(VacinationActivity.this, "Added Successfully...", Toast.LENGTH_SHORT).show();


                }
                else
                {
                    Toast.makeText(VacinationActivity.this, "Please Select atleast 1 Dose..", Toast.LENGTH_SHORT).show();
                }*/



        });

        btupdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String dose=spinnerdose.getSelectedItem().toString();
                String date=editdate.getText().toString();

                if (myDBHelper1.updateContact(ID,dose,dose,date))
                {
                    Toast.makeText(VacinationActivity.this, "Updated Succesfully", Toast.LENGTH_SHORT).show();
                    loadList();
                }

            }
        });

       /* listview.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
            //    ID =Integer.parseInt(doselist.get(position).toString());

                btadd.setVisibility(View.INVISIBLE);
                btupdate.setVisibility(View.VISIBLE);

                ArrayList<String> doselist = myDBHelper1.getData(ID);

                spinnerdose.setSelection(0);
                editdate.setText(doselist.get(1));





            }
        });

*/


       /* listview.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {

                ID=Integer.parseInt(doselist.get(position).toString());
                callDialog(ID);
                return true;

            }
        });*/


    }

    public  void callDialog(String id)
    {
        AlertDialog.Builder builder=new AlertDialog.Builder(this);
        builder.setTitle("Confirmation !!");
        builder.setMessage("Are you sure you want to delete this Dose?");

        builder.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
        @Override
        public void onClick(DialogInterface dialog, int which) {
            if (myDBHelper1.deleteContact(Integer.parseInt(id)))
            {
                Toast.makeText(VacinationActivity.this, "Deleted Succesfully", Toast.LENGTH_SHORT).show();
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
    public  void loadList()
    { ArrayList doselist=new ArrayList();
        doselist=myDBHelper1.getAllContactsId();
        ArrayList<String> arrayListDose=new ArrayList<>();
        ArrayList<String> arrayListType=new ArrayList<>();
        ArrayList<String> arrayListDate=new ArrayList<>();
        ArrayList<String> arrayListID=new ArrayList<>();
        ArrayList<String> pname=new ArrayList<>();

        Cursor cursor=myDBHelper1.getAllData(animalName);
        cursor.moveToFirst();

        while (cursor.isAfterLast()==false)
        {
            arrayListID.add(cursor.getString(cursor.getColumnIndex(MyDBHelper.COLUMN_ID)));
            arrayListType.add(cursor.getString(cursor.getColumnIndex(MyDBHelper.TABLE_DOSE)));

            arrayListDose.add(cursor.getString(cursor.getColumnIndex(MyDBHelper.COLUMN_NAME)));
            arrayListDate.add(cursor.getString(cursor.getColumnIndex(MyDBHelper.COLUMN_DATE)));
            cursor.moveToNext();
        }

        CustomAdapter customAdapter = new CustomAdapter(VacinationActivity.this,doselist,arrayListID,arrayListType,arrayListDose,arrayListDate);
       listview.setAdapter(customAdapter);
        customAdapter.onclick(new List() {
            @Override
            public void OnClick(int position, String text, Object obj) {
                String id = (String) obj;
                callDialog(id);
            }
        });


        btadd.setVisibility(View.VISIBLE);
        btupdate.setVisibility(View.INVISIBLE);
        spinnerdose.getSelectedItem();
        editdate.setText("");




    }



}