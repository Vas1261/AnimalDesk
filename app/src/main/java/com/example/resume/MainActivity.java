package com.example.resume;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.util.Objects;

public class MainActivity extends AppCompatActivity {

    private EditText username;
    private EditText password;
    private Button button;
    private TextView signup;

    String et_username;
    String et_password;

    private SharePref pref;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);




        pref = SharePref.getInstance(this);

        username = findViewById(R.id.name);
        password = findViewById(R.id.password);

        button = findViewById(R.id.login_button);
        signup=findViewById(R.id.signup);


        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {




            et_username = username.getText().toString().trim();
            et_password = password.getText().toString().trim();

            try {


                String[] data = pref.getEmailPass().split("-");
                String email = data[0].trim();
                String pass = data[1].trim();
                Log.d("AXE",email+" == "+et_username+" \n "+pass+" == "+et_password+" \n\n --> "+Objects.equals(et_username, email)+" == "+Objects.equals(et_password, pass));

                if(Objects.equals(et_username, email) && Objects.equals(et_password, pass)) {
                    Toast.makeText(MainActivity.this, "Login Success", Toast.LENGTH_SHORT).show();
                    pref.saveToken("234567u8y432q2345676543");
                    startActivity(new Intent(MainActivity.this,GridActivity.class));

                } else {
                    Toast.makeText(MainActivity.this, "Wrong Username and password", Toast.LENGTH_SHORT).show();
                    return;
                }

            }catch (Exception e) {
                e.printStackTrace();
                Toast.makeText(MainActivity.this, "Oops, Wrong Username and password", Toast.LENGTH_SHORT).show();
                return;
            }

        }



    });

        signup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(MainActivity.this,RegisterActivity.class);
                startActivity(intent);
            }
        });
    }
}

