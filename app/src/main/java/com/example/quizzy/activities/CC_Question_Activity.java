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

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.AppCompatButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.quizzy.R;

public class CC_Question_Activity extends AppCompatActivity {

    String[] questions = {
            "Q1. Who invented C++?",
            "Q2. Which is more effective while calling the C++ functions?",
            "Q3. Which of the following is the correct syntax of including a user defined header files in C++?",
            "Q4. Which of the following is used for comments in C++?",
            "Q5. Which of the following is not a type of Constructor in C++?"
    };

    String[] answer = {
            "D. Bjarne Stroustrup",
            "D. call by reference",
            "B.  #include “userdefined”",
            "D. both // comment or /* comment */ ",
            "D. Friend constructor "
    };

    String[] options = {
            "A. Dennis Ritchie","B. Ken Thompson","C. Brian Kernighan","D. Bjarne Stroustrup",
            "A. call by object","B. call by pointer","C. call by value","D. call by reference",
            "A. #include [userdefined]","B. #include “userdefined”","C. #include <userdefined.h>","D. #include <userdefined>",
            "A. /* comment */","B. // comment */","C. // comment","D. both // comment or /* comment */",
            "A. Default constructor","B. Parameterized constructor","C. Copy constructor","D. Friend constructor "

    };

    int flag = 0;
    public static int marks=0,correct=0, wrong=0;

    TextView txtQuestion, txtShow_Answer;
    TextView ExitQuiz;
    RadioButton btnA, btnB, btnC, btnD;
    Button btnNext, btnPrev, btnSubmit;
    AppCompatButton btnShow_ans;
    RadioGroup ansGroup;
    private TextView QusNum;

    @SuppressLint({"MissingInflatedId", "CutPasteId", "SetTextI18n"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cc_question);
        @SuppressLint({"MissingInflatedId", "LocalSuppress", "CutPasteId"})
        TextView textView =(TextView) findViewById(R.id.QusNum);
        Intent intent = getIntent();

        QusNum = findViewById(R.id.QusNum);
        btnNext =findViewById(R.id.btnNext);
        btnPrev = findViewById(R.id.btnPrevious);
        btnSubmit = findViewById(R.id.btnSubmit);
        btnShow_ans =findViewById(R.id.btnShow_ans);
        txtQuestion = findViewById(R.id.txtQuestion);
        txtShow_Answer=findViewById(R.id.txtShow_Answer);
        ExitQuiz=findViewById(R.id.ExitQuiz);

        ansGroup= findViewById(R.id.answerGroup);
        btnA = findViewById(R.id.btnA);
        btnB = findViewById(R.id.btnB);
        btnC = findViewById(R.id.btnC);
        btnD = findViewById(R.id.btnD);

        txtQuestion.setText(questions[flag]);
        btnA.setText(options[0]);
        btnB.setText(options[1]);
        btnC.setText(options[2]);
        btnD.setText(options[3]);
        QusNum.setText(flag+1 + "/" + questions.length);
        btnSubmit.setVisibility(View.GONE);
        txtShow_Answer.setVisibility(View.GONE);
        btnPrev.setVisibility(View.GONE);

        btnNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               if(ansGroup.getCheckedRadioButtonId()== -1){
                   Toast.makeText(CC_Question_Activity.this, "select one", Toast.LENGTH_SHORT).show();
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
                    btnA.setText(options[flag*4]);
                    btnB.setText(options[flag*4+1]);
                    btnC.setText(options[flag*4+2]);
                    btnD.setText(options[flag*4+3]);
                    QusNum.setText(flag+1 + "/" + questions.length);
                    btnSubmit.setVisibility(View.GONE);

                }
                else {

                    marks=correct;
                    btnNext.setVisibility(View.GONE);
                    btnSubmit.setVisibility(View.VISIBLE);
                    Toast.makeText(CC_Question_Activity.this, "Submit Quiz", Toast.LENGTH_SHORT).show();
                }
                ansGroup.clearCheck();
                txtShow_Answer.setVisibility(View.GONE);


            }
        });


        ExitQuiz.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog dialog = new AlertDialog.Builder(CC_Question_Activity.this).setMessage("Do you want to exit quiz").setIcon(R.drawable.outline_auto_delete_24)
                        .setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                Intent intent1 = new Intent(CC_Question_Activity.this, Result_CC_Activity.class);
                                startActivity(intent1);
                            }
                        }).setNegativeButton("No", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {

                            }
                        }).show();
            }
        });

        btnPrev.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(flag>=0){

                    txtQuestion.setText(questions[flag]);
                    btnA.setText(options[flag*4]);
                    btnB.setText(options[flag*4+1]);
                    btnC.setText(options[flag*4+2]);
                    btnD.setText(options[flag*4+3]);
                    QusNum.setText(flag+1 + "/" + questions.length);
                    flag--;





                }
                else {
                    btnPrev.setVisibility(View.GONE);
                }
                btnSubmit.setVisibility(View.GONE);
                btnNext.setVisibility(View.VISIBLE);

            }
        });

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(CC_Question_Activity.this, Result_CC_Activity.class));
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
                    Toast.makeText(CC_Question_Activity.this, " ", Toast.LENGTH_SHORT).show();
                }

            }
        });



    }
}