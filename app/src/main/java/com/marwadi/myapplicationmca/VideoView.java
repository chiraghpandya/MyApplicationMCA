package com.marwadi.myapplicationmca;

import android.annotation.SuppressLint;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class VideoView extends AppCompatActivity {
    Button btnplay;
    android.widget.VideoView vv;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_video_view);

        btnplay=findViewById(R.id.btnplay);
        vv=findViewById(R.id.vv);

        btnplay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Uri localUri = Uri.parse("https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ElephantsDream.mp4");
                vv.setVideoURI(localUri);
                vv.start();
            }
        });
    }
}