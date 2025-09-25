package com.example.mymusicplayer;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.airbnb.lottie.LottieAnimationView;

public class Loader extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_loader);

        LottieAnimationView l;
        l = findViewById(R.id.lottie);
        l.setAnimation(R.raw.animation);
        l.playAnimation();
        l.loop(true);


    new Handler().postDelayed(new Runnable() {
        @Override
        public void run() {
            Intent i = new Intent(Loader.this, MainActivity.class);
            startActivity(i);
            finish();
        }
    },2000);


    }




}