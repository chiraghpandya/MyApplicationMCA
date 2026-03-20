package com.marwadi.myapplicationmca;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SharedpreferenceDemo extends AppCompatActivity {
    EditText edenter;
    TextView txtshow;
    Button btnsave,btnshow;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sharedpreference_demo);

        edenter=findViewById(R.id.edenter);
        txtshow=findViewById(R.id.txtshow);
        btnsave=findViewById(R.id.btnsave);
        btnshow=findViewById(R.id.btnshow);

        SharedPreferences sp=(SharedPreferences) getSharedPreferences("Mypref",MODE_PRIVATE);

        btnsave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String name= edenter.getText().toString().trim();
                SharedPreferences.Editor editor=sp.edit();
                editor.putString("username",name);
                editor.apply();
                Toast.makeText(SharedpreferenceDemo.this, "Saved", Toast.LENGTH_SHORT).show();
            }
        });


        btnshow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String savedName=sp.getString("username","No data available");
                txtshow.setText(savedName);
            }
        });

    }
}