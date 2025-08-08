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

public class ResultActivity extends AppCompatActivity {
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
        setContentView(R.layout.activity_result);
        txtYourScore=findViewById(R.id.txtYourScore);
        btnRestart=findViewById(R.id.btnRestart);
        txtResult=findViewById(R.id.txtResult);
        img=findViewById(R.id.img);

        circularProgressBar=findViewById(R.id.circularProgressbar);
        circularProgressBar.setProgress(QuestionActivity.correct);

//        for all correct answer

        StringBuffer sb1 = new StringBuffer();
        sb1.append("Your Score: ").append(QuestionActivity.correct + "/5");


        StringBuffer sb4 = new StringBuffer();
        sb4.append(QuestionActivity.correct).append("/").append("5");



        txtYourScore.setText(sb1);
        txtResult.setText(sb4);

        QuestionActivity.correct=0;
        QuestionActivity.wrong=0;

        btnRestart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(ResultActivity.this, MainActivity.class);
                startActivity(intent);
            }
        });

    }
}