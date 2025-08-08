package com.example.quizzy.activities;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

import com.example.quizzy.R;

public class QuestionActivity extends AppCompatActivity {

    String[] questions = {
            "Q1. When was C programming developed?",
            "Q2. What was C programming adapted from?",
            "Q3. Which of the following is not a variable type in c programming?",
            "Q4. What is the use of print f in c programming?",
            "Q5. What does a do-while loop do?"
    };
    String[] answer = {
            "D. The 1972s",
            "B. Combined programming language",
            "C. While loop",
            "A. Helps in the printing of a string on the output screen",
            "B. Processes the code at least once and then repeats"
    };
    String[] option = {
            "A. The 1950s","B. The 1960s", "C. The 1980s", "D. The 1972s",
            "A. C++", "B. Combined programming language", "C. python", "D. All of the above",
            "A. Float", "B. Int", "C. While loop", "D. All of the above",
            "A. Helps in the printing of a string on the output screen", "B. Processes the variables in a program", "C. Is a variable type", "D. All of the above",
            "A. Repeats the process infinitely", "B. Processes the code at least once and then repeats", "C. Repeats only once","D. All of the above"
    };

    int flag = 0;
    public static int marks = 0,correct = 0, wrong = 0;

    TextView txtQuestion,  txtShow_Answer;
    TextView ExitQuiz;
    RadioButton btnA, btnB, btnC, btnD;
    Button btnNext, btnPrev, btnSubmit;
    RadioGroup ansGroup;
    AppCompatButton btnShow_ans;
    private TextView QusNum;

    @SuppressLint({"MissingInflatedId", "SetTextI18n", "CutPasteId"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_question);
        TextView textView = (TextView) findViewById(R.id.QusNum);
        Intent intent = getIntent();

        QusNum = findViewById(R.id.QusNum);
        btnNext =findViewById(R.id.btnNext);
        btnPrev = findViewById(R.id.btnPrevious);
        btnSubmit = findViewById(R.id.btnSubmit);
        btnShow_ans =findViewById(R.id.btnShow_ans);
        txtShow_Answer=findViewById(R.id.txtShow_Answer);
        txtQuestion = findViewById(R.id.txtQuestion);
        ExitQuiz=findViewById(R.id.ExitQuiz);


        ansGroup= findViewById(R.id.answerGroup);
        btnA = findViewById(R.id.btnA);
        btnB = findViewById(R.id.btnB);
        btnC = findViewById(R.id.btnC);
        btnD = findViewById(R.id.btnD);


        txtQuestion.setText(questions[flag]);
        btnA.setText(option[0]);
        btnB.setText(option[1]);
        btnC.setText(option[2]);
        btnD.setText(option[3]);

        QusNum.setText(flag+1 + "/" + questions.length);

        btnSubmit.setVisibility(View.GONE);
        txtShow_Answer.setVisibility(View.GONE);
        btnPrev.setVisibility(View.GONE);

        btnNext.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View v) {
                if(ansGroup.getCheckedRadioButtonId()== -1){
                    Toast.makeText(QuestionActivity.this, "please select one", Toast.LENGTH_SHORT).show();
                     return;
                }
                RadioButton ans = findViewById(ansGroup.getCheckedRadioButtonId());
                String ansText = ans.getText().toString();


                if(ansText.equals(answer[flag])){
                    correct ++;
                }
                else {
                    wrong++;
                }
                flag++;
                btnPrev.setVisibility(View.VISIBLE);

                    if(flag<questions.length){

                        txtQuestion.setText(questions[flag]);
                        btnA.setText(option[flag*4]);
                        btnB.setText(option[flag*4+1]);
                        btnC.setText(option[flag*4+2]);
                        btnD.setText(option[flag*4+3]);
                        QusNum.setText(flag+1 + "/" + questions.length);
                        btnSubmit.setVisibility(View.GONE);

                    }
                    else {
                        marks=correct;
                        btnNext.setVisibility(View.GONE);
                        btnSubmit.setVisibility(View.VISIBLE);
                        btnSubmit.setVisibility(View.VISIBLE);
                        Toast.makeText(QuestionActivity.this, "Submit Quiz", Toast.LENGTH_SHORT).show();
                    }
                    ansGroup.clearCheck();
                txtShow_Answer.setVisibility(View.GONE);


                }

        });


        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent in = new Intent(QuestionActivity.this, ResultActivity.class);
                startActivity(in);

            }
        });


        btnPrev.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(flag>0){

                    txtQuestion.setText(questions[flag]);
                    btnA.setText(option[flag*4]);
                    btnB.setText(option[flag*4+1]);
                    btnC.setText(option[flag*4+2]);
                    btnD.setText(option[flag*4+3]);
                    QusNum.setText(flag+1 + "/" + questions.length);
                    flag--;

                }
                else {
                    btnPrev.setVisibility(View.GONE);
                }
            }
        });


     ExitQuiz.setOnClickListener(new View.OnClickListener() {
               @Override
                public void onClick(View v) {
                   AlertDialog  dialog = new AlertDialog.Builder(QuestionActivity.this).setMessage("Do you want to exit quiz").setIcon(R.drawable.outline_auto_delete_24)
                           .setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                               @Override
                               public void onClick(DialogInterface dialog, int which) {
                                   Intent intent1 = new Intent(QuestionActivity.this, ResultActivity.class);
                                   startActivity(intent1);
                               }
                           }).setNegativeButton("No", new DialogInterface.OnClickListener() {
                               @Override
                               public void onClick(DialogInterface dialog, int which) {

                               }
                           }).show();

          }
             });


        btnShow_ans.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(flag<=questions.length){
                    txtShow_Answer.setText("Answer " + answer[flag]);
                    txtShow_Answer.setVisibility(View.VISIBLE);
                }
                else {
                    Toast.makeText(QuestionActivity.this, " ", Toast.LENGTH_SHORT).show();
                }

            }
        });



    }
}