package com.example.quizzy.activities;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.quizzy.MainActivity;
import com.example.quizzy.R;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.Firebase;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;

public class LogIn_Activity extends AppCompatActivity {
    TextView txtSignUp;
    Button btnLogin;
    EditText inputEmail, inputPassword;
    ProgressBar progressBar;
    FirebaseAuth fauth ;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_log_in);
        txtSignUp=findViewById(R.id.txtSignUp);
        btnLogin=findViewById(R.id.btnLogin);
        inputEmail=findViewById(R.id.inputEmail);
        inputPassword=findViewById(R.id.inputPassword);
        progressBar=findViewById(R.id.progressbar);

        fauth = FirebaseAuth.getInstance();

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        txtSignUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent signup = new Intent(LogIn_Activity.this,SignUpActivity.class);
                startActivity(signup);
                finish();
            }
        });

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               String email = inputEmail.getText().toString().trim();
               String password = inputPassword.getText().toString().trim();

               if(email.isEmpty()){
                   inputEmail.setError("Email is Required");
                   return;
               }if(password.isEmpty()){
                   inputPassword.setError("Password is Required");
                   return;
                }
               progressBar.setVisibility(View.VISIBLE);

               fauth.signInWithEmailAndPassword(email,password).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                   @Override
                   public void onComplete(@NonNull Task<AuthResult> task) {
                       if(task.isSuccessful()){
                           Toast.makeText(LogIn_Activity.this, "Logged in Successfully", Toast.LENGTH_SHORT).show();
                           startActivity(new Intent(LogIn_Activity.this, MainActivity.class));
                       }
                       else {
                           Toast.makeText(LogIn_Activity.this, "Please Enter valid Email or Password", Toast.LENGTH_SHORT).show();
                           progressBar.setVisibility(View.GONE);
                       }
                   }
               });
            }
        });
    }
}