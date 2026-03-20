package com.marwadi.myapplicationmca;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.MultiAutoCompleteTextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity4 extends AppCompatActivity {
    AutoCompleteTextView actv1;
    MultiAutoCompleteTextView mctv1;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main4);
        String[] city={"Rajkot","Ahmedabad","Rajula","Anand","Anjar"};

        actv1=findViewById(R.id.actv1);
        mctv1=findViewById(R.id.mctv1);
        ArrayAdapter ad=new ArrayAdapter(this, android.R.layout.simple_list_item_1,city);

        actv1.setAdapter(ad);
        mctv1.setAdapter(ad);
    }
}