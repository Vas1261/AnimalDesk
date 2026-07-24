package com.example.resume;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class MyDBHelper extends SQLiteOpenHelper {
    public static final String DATABASE_DOSE = "MyDB.db";

   public static final String TABLE_DOSE = "contacts";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_DOSE="animaltype";
    public   static final String COLUMN_NAME = "dose";
   public static final String COLUMN_DATE = "date";
   public static final String COLUMN_ANIMAL ="animalname";
    private SQLiteDatabase db;


    public MyDBHelper(Context applicationContext) {
        super(applicationContext,DATABASE_DOSE,null,4);

    }


    @Override
    public void onCreate(SQLiteDatabase db) {
        System.out.println("on create database ");
        try {
            db.execSQL("create table contacts ( id integer primary key, dose text,animaltype text, date text,animalname text)");
        }catch (Exception e)
        {
         System.out.println(e.getCause());
        }

    }
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("drop table  contacts");
        onCreate(db);


    }




   /* public boolean insertContact(String dose, String date){
        return true;
    }*/
    public boolean insertContact(String dosse,String dose, String date,String animal) {

        SQLiteDatabase db=this.getWritableDatabase();
        ContentValues contentValues=new ContentValues();
        contentValues.put(COLUMN_NAME,dose);
        contentValues.put(COLUMN_DOSE,dosse);
        contentValues.put(COLUMN_DATE,date);
        contentValues.put(COLUMN_ANIMAL,animal);

        db.insert(TABLE_DOSE,null,contentValues);

        return true;

       /* SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COLUMN_NAME,name);
        contentValues.put(COLUMN_PHONE_NO,phone);

        db.insert(TABLE_NAME,null,contentValues);

        return true;*/
    }

    public boolean updateContact(int id, String dose, String dos,String date) {

        SQLiteDatabase db=this.getWritableDatabase();
        ContentValues contentValues=new ContentValues();
        contentValues.put(COLUMN_NAME,dose);
        contentValues.put(COLUMN_DOSE,dos);
        contentValues.put(COLUMN_DATE,date);

        db.update(TABLE_DOSE,contentValues,"id = ?",new String[]{Integer.toString(id)});

        return true;

    }

  //  public ArrayList<String> getData(int animalName) {return null;}


    @SuppressLint("Range")
    public ArrayList<String> getData(int id) {
        ArrayList<String> doselist = new ArrayList<>();
  try {

      SQLiteDatabase db = this.getReadableDatabase();

      Cursor cursor = db.rawQuery("select * from contacts where id = "+ id + " ", null);
      cursor.moveToFirst();

      while (cursor.isAfterLast() == false) {
          doselist.add(cursor.getString(cursor.getColumnIndex(COLUMN_DOSE)));
          doselist.add(cursor.getString(cursor.getColumnIndex(COLUMN_NAME)));
          doselist.add(cursor.getString(cursor.getColumnIndex(COLUMN_DATE)));
          cursor.moveToNext();
      }
      return doselist;
  }catch (Exception e)
  {
      e.printStackTrace();
  }
  return  doselist;

    }

    public boolean deleteContact(int id) {

        SQLiteDatabase db = this.getWritableDatabase();

        int result =  db.delete(TABLE_DOSE,"ID = ?",new String[]{String.valueOf((id))});

        return result!=0;

    }

    @SuppressLint("Range")
    public ArrayList<String> getAllContactsId(String animalName) {
        ArrayList doselist=new ArrayList<String>();
        try {
            String animaldose = "SELECT  * FROM " + TABLE_DOSE + " WHERE " + COLUMN_ANIMAL + " = '" + animalName+"'";
            SQLiteDatabase db = this.getReadableDatabase();


            Cursor cursor = db.rawQuery(animaldose, null);
            cursor.moveToFirst();

            while (!cursor.isAfterLast()) {
                doselist.add(cursor.getString(cursor.getColumnIndex(COLUMN_ID)));
                cursor.moveToNext();

            }


        }catch (Exception e){
            e.printStackTrace();
        }
        return doselist;


    }

    public Cursor getAllData(String animalName) {

        SQLiteDatabase db=this.getReadableDatabase();
        String animaldoseSql = "SELECT  * FROM " + TABLE_DOSE + " WHERE " + COLUMN_ANIMAL + " = '" + animalName+"'";

        Cursor cursor=db.rawQuery(animaldoseSql,null);
        return  cursor;

    }


    @SuppressLint("Range")
    public ArrayList<String> getAllContactsId() {
        ArrayList doselist=new ArrayList<java.lang.String>();
        java.lang.String animaldose = "SELECT  * FROM " + TABLE_DOSE;
        SQLiteDatabase db=this.getReadableDatabase();



        Cursor cursor=db.rawQuery(animaldose,null);
        cursor.moveToFirst();

        while (!cursor.isAfterLast())
        {
            doselist.add(cursor.getString(cursor.getColumnIndex(COLUMN_ID)));
            cursor.moveToNext();

        }
        return doselist;

      /*  ArrayList arrayList = new ArrayList();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery("select * from contacts ",null);
        cursor.moveToFirst();

        while (cursor.isAfterLast() == false)
        {
            arrayList.add(cursor.getString(cursor.getColumnIndex(COLUMN_ID)));
            cursor.moveToNext();
        }

        return arrayList;*/


    }

   /* public boolean insertContact(String dose1, String dosse, String date1, String animalName) {
    }*/












    /*public Integer deleteData(int id) {
        SQLiteDatabase db=this.getWritableDatabase();

        int viewdlt= db.delete(TABLE_DOSE,"ID=?",new String[]{id});
        db.close();
        return viewdlt;
    }*/
/*
    public  Integer deleteData(String id)
    {
        SQLiteDatabase db=this.getWritableDatabase();
        return db.delete(TABLE_DOSE,"ID=?",new String[]{id});
    }
*/
}
