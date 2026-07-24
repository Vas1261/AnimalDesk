package com.example.resume;

import android.content.Context;
import android.content.SharedPreferences;


public class SharePref {

    private Context context;
    private static SharePref sInstance;
    private SharedPreferences sharedPreferences;

    private final String PREF_MANAGER="InnovationsHub";


    private SharePref(Context ctx) {
        super();
        if (ctx != null) {
            context = ctx;
            initPref();
        }
    }

    private synchronized void initPref() {
        if (context != null) {
            sharedPreferences = context.getSharedPreferences(PREF_MANAGER, Context.MODE_PRIVATE);
            sharedPreferences.edit().apply();
        }
    }

    public static synchronized SharePref getInstance(Context context) {
        if (sInstance == null) {
            sInstance = new SharePref(context);
        }
        return sInstance;
    }


    public void saveEmailPass(String emailPass) {
        initPref();
        sharedPreferences.edit().putString("email",emailPass).apply();
    }
    public String getEmailPass() {
        initPref();
        return sharedPreferences.getString("email",null);
    }

    public void saveToken(String token) {
        initPref();
        sharedPreferences.edit().putString("token",token).apply();
    }

    public String getToken() {
        initPref();
        return sharedPreferences.getString("token",null);
    }

    public void saveDetails(String data) {
        initPref();
        sharedPreferences.edit().putString("data",data).apply();
    }

    public String getDetails() {
        initPref();
        return sharedPreferences.getString("data",null);
    }

    public void clearAll() {
        initPref();
        sharedPreferences.edit().clear().apply();
    }











}

