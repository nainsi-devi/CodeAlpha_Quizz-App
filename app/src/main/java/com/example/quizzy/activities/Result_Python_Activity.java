package com.example.quizzy.activities;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.quizzy.MainActivity;
import com.example.quizzy.R;
import com.mikhaellopez.circularprogressbar.CircularProgressBar;

public class Result_Python_Activity extends AppCompatActivity {
    TextView txtYourScore;
    Button btnRestart;
    ImageView img;
    CircularProgressBar circularProgressBar;
    TextView txtResult;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_result_python);

        txtYourScore=findViewById(R.id.txtYourScore);
        btnRestart=findViewById(R.id.btnRestart);
        txtResult=findViewById(R.id.txtResult);
        img=findViewById(R.id.img);

        circularProgressBar=findViewById(R.id.circularProgressbar);
        circularProgressBar.setProgress(Python_Questions_Activity.correct);

//        for all correct answer

        StringBuffer sb1 = new StringBuffer();
        sb1.append("Your Score: ").append(Python_Questions_Activity.correct + "/5");


        StringBuffer sb4 = new StringBuffer();
        sb4.append(Python_Questions_Activity.correct).append("/").append("5");



        txtYourScore.setText(sb1);
        txtResult.setText(sb4);

        Python_Questions_Activity.correct=0;
        Python_Questions_Activity.wrong=0;

        btnRestart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(Result_Python_Activity.this, MainActivity.class);
                startActivity(intent);
            }
        });
    }
}