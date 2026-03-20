package com.marwadi.myapplicationmca;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Calculator extends AppCompatActivity {
    TextView txt2;
    EditText ed1, ed2;
    Button btn1, btn2, btn3, btn4;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calculator);

        txt2 = findViewById(R.id.txt2);
        ed1 = findViewById(R.id.ed1);
        ed2 = findViewById(R.id.ed2);
        btn1 = findViewById(R.id.btn1);
        btn2 = findViewById(R.id.btn2);
        btn3 = findViewById(R.id.btn3);
        btn4 = findViewById(R.id.btn4);

        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                try {
                    int a = Integer.parseInt(ed1.getText().toString().trim());
                    int b = Integer.parseInt(ed2.getText().toString().trim());
                    txt2.setText(String.valueOf(a + b));
                } catch (NumberFormatException ex) {
                    txt2.setText("Invalid input");
                }
            }
        });

        btn2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                try {
                    int a = Integer.parseInt(ed1.getText().toString().trim());
                    int b = Integer.parseInt(ed2.getText().toString().trim());
                    txt2.setText(String.valueOf(a - b));
                } catch (NumberFormatException ex) {
                    txt2.setText("Invalid input");
                }
            }
        });

        btn3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                try {
                    int a = Integer.parseInt(ed1.getText().toString().trim());
                    int b = Integer.parseInt(ed2.getText().toString().trim());
                    txt2.setText(String.valueOf(a * b));
                } catch (NumberFormatException ex) {
                    txt2.setText("Invalid input");
                }
            }
        });

        btn4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                try {
                    int a = Integer.parseInt(ed1.getText().toString().trim());
                    int b = Integer.parseInt(ed2.getText().toString().trim());
                        txt2.setText(String.valueOf(a / b));

                } catch (NumberFormatException ex) {
                    txt2.setText("Invalid input");
                }
            }
        });
    }
}
