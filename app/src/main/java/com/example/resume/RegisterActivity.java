package com.example.resume;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

public class RegisterActivity extends AppCompatActivity {

    private EditText fName;
    private EditText lName;
    private EditText email;
    private EditText pass;
    private Boolean isIntrested;
    private String gender;
    private Button button;
    private RadioGroup group1;
    private RadioGroup group2;

    private SharePref pref;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);


        pref = SharePref.getInstance(this);

        fName = findViewById(R.id.editfirst);
        lName = findViewById(R.id.editlast);
        email = findViewById(R.id.editemail);
        pass = findViewById(R.id.editpassword);
        group1 = findViewById(R.id.Radiogroup);
        group2 = findViewById(R.id.Radiogroup1);
        button = findViewById(R.id.btup);


        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String firstName = fName.getText().toString();
                String lastName = lName.getText().toString();
                String mEmail = email.getText().toString();
                String password = pass.getText().toString();

                if(firstName.isEmpty()) {
                    fName.setError("Please Enter First Name");
                    fName.requestFocus();
                    return;
                }

                if (lastName.isEmpty()) {
                    lName.setError("Please Enter Last Name");
                    lName.requestFocus();
                    return;
                }

                if(mEmail.isEmpty()) {
                    email.setError("Please Enter Email id");
                    email.requestFocus();
                    return;
                }

                if(password.isEmpty()) {
                    pass.setError("Please Enter Password");
                    pass.requestFocus();
                    return;
                }

                if(isIntrested == null) {
                    Toast.makeText(RegisterActivity.this, "Please tell us you intrested in animal or not", Toast.LENGTH_SHORT).show();
                    return;
                }

                if(gender == null) {
                    Toast.makeText(RegisterActivity.this, "Please tell us your gender", Toast.LENGTH_SHORT).show();
                    return;
                }

                String details = firstName+"-"+lastName+"-"+mEmail+"-"+password+"-"+isIntrested+"-"+gender;
                pref.saveDetails(details);

                String emailPass = mEmail+"-"+password;
                pref.saveEmailPass(emailPass);

                Toast.makeText(RegisterActivity.this, "Registration Successfull", Toast.LENGTH_SHORT).show();
                finish();
            }
        });

        group1.setOnCheckedChangeListener((group, checkedId) -> {

            if(checkedId == R.id.radioyes) {
                isIntrested = true;
            } else {
                isIntrested = false;
            }
        });

        group2.setOnCheckedChangeListener((group, checkedId) -> {
            if(checkedId == R.id.female) {
                gender = "Male";
            } else gender = "Female";
        });
    }
}