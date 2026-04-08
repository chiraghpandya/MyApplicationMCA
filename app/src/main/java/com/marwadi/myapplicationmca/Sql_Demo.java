package com.marwadi.myapplicationmca;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Sql_Demo extends AppCompatActivity {
    EditText ednm;
    Button btnSave,btnLoad;
    TextView tvresult;
    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sql_demo);

        ednm=findViewById(R.id.ednm);
        btnSave=findViewById(R.id.btnSave);
        btnLoad=findViewById(R.id.btnLoad);
        tvresult=findViewById(R.id.tvresult);

        dbHelper=new DBHelper(this);

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String name=ednm.getText().toString().trim();
                dbHelper.insertData(name);
                tvresult.setText("SAVED TO DB");
            }
        });


        btnLoad.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String data=dbHelper.getData();
                tvresult.setText(data);

            }
        });
    }
}