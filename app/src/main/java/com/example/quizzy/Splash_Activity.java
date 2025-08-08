package com.example.quizzy;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.quizzy.activities.LogIn_Activity;
import com.example.quizzy.activities.SignUpActivity;

public class Splash_Activity extends AppCompatActivity {
    TextView txtNainsi;
    ImageView img;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_splash);
        txtNainsi=findViewById(R.id.txtNainsi);
        img=findViewById(R.id.img);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                SharedPreferences pref = getSharedPreferences("login",MODE_PRIVATE);
              Boolean check =   pref.getBoolean("flag",false);
                Intent intent;
              if(check){
                  intent = new Intent(Splash_Activity.this, MainActivity.class);
              }else {
                  intent=new Intent(Splash_Activity.this, SignUpActivity.class);
              }


             startActivity(intent);
             finish();

            }
        },4000);

        Animation animation = AnimationUtils.loadAnimation(this,R.anim.img_anim);
        txtNainsi.setAnimation(animation);
        img.setAnimation(animation);
    }
}