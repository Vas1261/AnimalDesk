package com.example.resume;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import android.Manifest;
import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.nfc.Tag;
import android.os.Build;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.telephony.PhoneNumberUtils;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import java.net.URLEncoder;
import java.util.Random;

public class ListActivity extends AppCompatActivity implements View.OnClickListener {

    TextView tablesr,tablename,tablelocation,tableaction,ta1,pramod,locationp,patil;
    TextView ta2,girish,locating,ta3,Thakur,locationt,locationt4,ta4,location1;
    TableRow row,row2,row3,row4,row5;
    ImageView call,call2,call3,call4,what,what2,what3,what4;
    private String contactID;
    private Object contact_number;
    private String contactNumber;
      Context context;
    private int WHATSAPP_NUMMBER;
    private Cursor cursor;
    private String name;
    private String phoneNumber;
    private Object Context;
    private boolean message;


    @RequiresApi(api = Build.VERSION_CODES.R)
    @SuppressLint("WrongViewCast")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list);

        tablesr = findViewById(R.id.tablesr);
        tablename = findViewById(R.id.tablename);
        tablelocation = findViewById(R.id.tablelocation);
        tableaction = findViewById(R.id.tableaction);
        ta1 = findViewById(R.id.ta1);
        pramod = findViewById(R.id.pramod);
        locationp = findViewById(R.id.locationp);
        call = findViewById(R.id.call);
        ta2 = findViewById(R.id.ta2);
        girish = findViewById(R.id.girish);
        locating = findViewById(R.id.locating);
        call2 = findViewById(R.id.call2);
        ta3 = findViewById(R.id.ta3);
        Thakur = findViewById(R.id.Thakur);
        locationt = findViewById(R.id.locationt);
        call3 = findViewById(R.id.call3);
        call4=findViewById(R.id.call4);
        row = findViewById(R.id.row);
        row2 = findViewById(R.id.row2);
        row3 = findViewById(R.id.row3);
        row4 = findViewById(R.id.row4);
        row5 = findViewById(R.id.row5);
        what = findViewById(R.id.what);
        what2 = findViewById(R.id.what2);
        what3 = findViewById(R.id.what3);
        ta4 = findViewById(R.id.ta4);
        what4=findViewById(R.id.what4);
        locationt4=findViewById(R.id.locationt1);
        call.setOnClickListener(this);
        call2.setOnClickListener(this::onClick);
        call3.setOnClickListener(this::onClick);
        call4.setOnClickListener(this::onClick);




        what.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                whatapp( v);
            }
        });

        what2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                whatapp(v);
            }
        });

        what3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                whatapp(v);
            }
        });
        what4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                whatapp(v);
            }
        });


    }





    private void requestPermissions() {
        ActivityCompat.requestPermissions(this,new String[]{Manifest.permission.CALL_PHONE},1);
    }

    @Override
    public void onBackPressed() {
        AlertDialog.Builder builder= new AlertDialog.Builder(ListActivity.this);
        builder.setTitle("Alert");
       // builder.setIcon(R.mipmap.ic_launcher);
        builder.setMessage("Are you sure you want to exit?");
        builder.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                finish();
            }
        });
        builder.setNegativeButton("No", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                Toast.makeText(ListActivity.this, "No", Toast.LENGTH_SHORT).show();
            }
        });
        builder.setNeutralButton("Cancel", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                Toast.makeText(ListActivity.this, "Cancel", Toast.LENGTH_SHORT).show();
            }
        });

        AlertDialog alertDialog = builder.create();
        alertDialog.setTitle("Exit");
        alertDialog.show();

    }


    private void whatapp(View v) {
        if (v.getId()==R.id.what)
        {
           String whatapp="919309886389";
           Intent what=new Intent(Intent.ACTION_VIEW,Uri.parse("http://api.whatsapp.com/send?phone=" +whatapp+ "&text= Welcome Doctor"));
           startActivity(what);
        }
        else if (v.getId()==R.id.what2)
        {
            String whatapp="919309886389";
            Intent whatin=new Intent(Intent.ACTION_VIEW,Uri.parse("http://api.whatsapp.com/send?phone=" +whatapp+ "&text= Welcome Doctor"));
            startActivity(whatin);
        }
        else if (v.getId()==R.id.what3)
        {
            String whatapp="919309886389";
            Intent iwhat=new Intent(Intent.ACTION_VIEW,Uri.parse("http://api.whatsapp.com/send?phone=" +whatapp+ "&text= Welcome Doctor"));
            startActivity(iwhat);
        }
        else if (v.getId()==R.id.what4)
        {
            String whatapp="919309886389";
            Intent iwhat=new Intent(Intent.ACTION_VIEW,Uri.parse("http://api.whatsapp.com/send?phone=" +whatapp+ "&text= Welcome Doctor"));
            startActivity(iwhat);
        }



    }

    @Override
    public void onClick(View v) {
        if (v.getId()==R.id.call)
        {
            String phonenumber="919890551820";
            Intent phoneintent=new Intent(Intent.ACTION_DIAL,Uri.parse("tel:" +phonenumber));
            startActivity(phoneintent);
        }
        else if (v.getId()==R.id.call2)
        {
            String phonenumber="919855181920";
            Intent intent=new Intent(Intent.ACTION_DIAL,Uri.parse("tel:" +phonenumber));
            startActivity(intent);
        }
        else if (v.getId()==R.id.call3)
        {
            String phonenumber="917588989055";
            Intent phoneintent1=new Intent(Intent.ACTION_DIAL,Uri.parse("tel:" +phonenumber));
            startActivity(phoneintent1);
        }
        else if (v.getId()==R.id.call4)
        {
            String phonenumber="917588989055";
            Intent phoneintent1=new Intent(Intent.ACTION_DIAL,Uri.parse("tel:" +phonenumber));
            startActivity(phoneintent1);
        }
    }

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {
        super.onPointerCaptureChanged(hasCapture);
    }


}


