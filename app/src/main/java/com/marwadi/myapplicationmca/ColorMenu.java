package com.marwadi.myapplicationmca;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class ColorMenu extends AppCompatActivity {
    LinearLayout main;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_color_menu2);
        androidx.appcompat.widget.Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        main = findViewById(R.id.main);

    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu)
    {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.main_menu, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        switch (item.getItemId()) {
            case R.id.Red:
                Toast.makeText(getApplicationContext(), "Red", Toast.LENGTH_SHORT).show();
                main.setBackgroundColor(getResources().getColor(R.color.Red));
                return true;

            case R.id.Blue:
                Toast.makeText(getApplicationContext(), "Blue", Toast.LENGTH_SHORT).show();
                main.setBackgroundColor(getResources().getColor(R.color.Blue));
                return true;

            case R.id.Yellow:
                Toast.makeText(getApplicationContext(), "Yellow", Toast.LENGTH_SHORT).show();
                main.setBackgroundColor(getResources().getColor(R.color.Yellow));
                return true;
        }
        return super.onOptionsItemSelected(item);
    }

    }
