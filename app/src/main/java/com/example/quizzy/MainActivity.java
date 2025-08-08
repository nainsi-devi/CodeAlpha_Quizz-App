package com.example.quizzy;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.example.quizzy.activities.CC_Question_Activity;
import com.example.quizzy.activities.Java_Questions_Activity;
import com.example.quizzy.activities.Javascript_Question_Activity;
import com.example.quizzy.activities.Kotlin_Question_Activity;
import com.example.quizzy.activities.LogIn_Activity;
import com.example.quizzy.activities.Python_Questions_Activity;
import com.example.quizzy.activities.QuestionActivity;
import com.example.quizzy.activities.SignUpActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class MainActivity extends AppCompatActivity {

    FirebaseAuth fAuth;
    FirebaseUser fUser;


    Toolbar toolbar;
    ImageView cImg, ccImg, javaImg, pythonImg, kotlinImg, javascriptImg;


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        toolbar=findViewById(R.id.toolbar);
        cImg=findViewById(R.id.cLanguage);
        ccImg=findViewById(R.id.ccLanguage);
        javaImg=findViewById(R.id.javaLanguage);
        pythonImg=findViewById(R.id.pythonLanguage);
        kotlinImg=findViewById(R.id.kotlinLanguage);
        javascriptImg=findViewById(R.id.javascriptLanguage);

        setSupportActionBar(toolbar);

        if(getSupportActionBar()!=null){
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Quizzy App");
        }




        fAuth=FirebaseAuth.getInstance();
        fUser=fAuth.getCurrentUser();
        if(fUser==null){
            Intent intent = new Intent(getApplicationContext(), SignUpActivity.class);
            startActivity(intent);
            finish();
        }



//        on language Image click buttons

        cImg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, QuestionActivity.class));
            }
        });

        ccImg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, CC_Question_Activity.class));

            }
        });

        javaImg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, Java_Questions_Activity.class));
            }
        });

        pythonImg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, Python_Questions_Activity.class));
            }
        });

        kotlinImg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, Kotlin_Question_Activity.class));
            }
        });

        javascriptImg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, Javascript_Question_Activity.class));
            }
        });



    }



    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if(id==R.id.homes){

        } else if (id==R.id.contactUs) {
            startActivity(new Intent(MainActivity.this, contactUs.class));

        } else if (id==R.id.share) {

            Intent intent =new Intent(Intent.ACTION_SEND);
            intent.setType("text/plain");
            intent.putExtra(Intent.EXTRA_TEXT, "Download this app using this link ");
            startActivity(Intent.createChooser(intent,"Share"));

        }else {

            FirebaseAuth.getInstance().signOut();
            Intent intent = new Intent(MainActivity.this, LogIn_Activity.class);
            startActivity(intent);
            finish();
            Toast.makeText(MainActivity.this, "Log Out", Toast.LENGTH_SHORT).show();


        }
        return true;
    }


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        new MenuInflater(this).inflate(R.menu.menu_item,menu);
        return super.onCreateOptionsMenu(menu);
    }
}