package com.marwadi.myapplicationmca;

import android.graphics.drawable.Animatable;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class TweenAnimation extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_tween_animation);
        TextView txt1=findViewById(R.id.txt1);
        Button alpha=findViewById(R.id.alpha);
        Button rotate=findViewById(R.id.rotate);
        Button scale=findViewById(R.id.scale);
        Button translate=findViewById(R.id.translate);

        alpha.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Animation animation = AnimationUtils.loadAnimation(TweenAnimation.this,R.anim.alpha);
                txt1.setAnimation(animation);
            }
        });

    }
}