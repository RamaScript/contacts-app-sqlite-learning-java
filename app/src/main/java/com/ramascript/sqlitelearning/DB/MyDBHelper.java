package com.ramascript.sqlitelearning.DB;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import com.ramascript.sqlitelearning.Models.ContactModel;

import java.nio.DoubleBuffer;
import java.util.ArrayList;

public class MyDBHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "ContactsDB";
    private static final int DATABASE_VERSION = 1;
    private static final String TABLE_CONTACT = "contacts";
    private static final String KEY_ID = "id";
    private static final String KEY_NAME = "name";
    private static final String KEY_PHONE_NUMBER = "phone_number" ;


    public MyDBHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        // Create table for contacts with columns id, name and phone number
        // query is create table contacts (id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, phone_number TEXT)

        db.execSQL("CREATE TABLE " + TABLE_CONTACT +
            "(" + KEY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + KEY_NAME + " TEXT,"
            + KEY_PHONE_NUMBER + " TEXT" + ")");

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        // Drop older table if existed
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CONTACT);
        // Create tables again
        onCreate(db);

    }

    public void addContact(String name, String phoneNo){
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(KEY_NAME,name);
        values.put(KEY_PHONE_NUMBER,phoneNo);

        db.insert(TABLE_CONTACT,null,values);
    }

    public ArrayList<ContactModel> fetchContact(){
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_CONTACT,null);
        ArrayList<ContactModel> arrContacts = new ArrayList<>();


        while (cursor.moveToNext()){
            ContactModel model = new ContactModel();
            model.setId(cursor.getInt(0));
            model.setName(cursor.getString(1));
            model.setPhone_no(cursor.getString(2));

            arrContacts.add(model);
        }

        return arrContacts;
    }

    public void updateContact(ContactModel contactModel){
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(KEY_PHONE_NUMBER,contactModel.getPhone_no());

        db.update(TABLE_CONTACT,values,KEY_ID + " = " + contactModel.getId(),null);
    }
}
