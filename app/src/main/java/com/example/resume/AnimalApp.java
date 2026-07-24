package com.example.resume;

import android.app.Application;

public class AnimalApp extends Application {
    public static  MyDBHelper getMyDBHelper() {

        return myDBHelper;
    }

    static MyDBHelper myDBHelper;
    @Override
    public void onCreate() {
        super.onCreate();
        myDBHelper=new MyDBHelper(getApplicationContext());
    }
}
