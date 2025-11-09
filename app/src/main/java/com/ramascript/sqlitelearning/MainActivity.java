package com.ramascript.sqlitelearning;

import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.ramascript.sqlitelearning.DB.MyDBHelper;
import com.ramascript.sqlitelearning.Models.ContactModel;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        MyDBHelper dbHelper = new MyDBHelper(this);

//        dbHelper.addContact("Rama","1231231231");
//        dbHelper.addContact("arjun","0987654321");
//        dbHelper.addContact("rajesh","1234567890");
//        dbHelper.addContact("suresh","1212121212");

        ContactModel model = new ContactModel();
        model.setId(8);
        model.setName("RK");
        model.setPhone_no("0000000000");
        dbHelper.updateContact(model);

        ArrayList<ContactModel> contactModel =  dbHelper.fetchContact();

        for (int i = 0; i < contactModel.size(); i++) {
            Log.d("CONTACT_INFO", "Name : " + contactModel.get(i).getName() + "PhoneNo : "+contactModel.get(i).getPhone_no());
        }
    }
}