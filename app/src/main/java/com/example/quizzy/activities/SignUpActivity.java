package com.example.quizzy.activities;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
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
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.Firebase;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class SignUpActivity extends AppCompatActivity {
    public static final String TAG = "TAG";
    TextView txtLogin;
    Button btnSignUp;
    ProgressBar progressBar;
    String userId;

    FirebaseAuth fauth;
    FirebaseFirestore fstore;


    EditText inputName,inputEmail, inputPassword, inputConformPassword;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sign_up);
        txtLogin=findViewById(R.id.txtLogin);
        btnSignUp=findViewById(R.id.btnSignUp);
        inputName=findViewById(R.id.inputName);
        inputEmail=findViewById(R.id.inputEmail);
        inputPassword=findViewById(R.id.inputPassword);
        inputConformPassword=findViewById(R.id.inputConformPassword);
        progressBar=findViewById(R.id.progressbar);

        fauth=FirebaseAuth.getInstance();
        fstore=FirebaseFirestore.getInstance();

        if(fauth.getCurrentUser()!=null){
            startActivity(new Intent(SignUpActivity.this, MainActivity.class));
            finish();
        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        txtLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent login = new Intent(SignUpActivity.this,LogIn_Activity.class);
                startActivity(login);
            }
        });

        btnSignUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {



              final String email = inputEmail.getText().toString().trim();
                    String password = inputPassword.getText().toString().trim();
              final String name = inputName.getText().toString();
              String conformPassword = inputConformPassword.getText().toString().trim();

              if(name.isEmpty()){
                  inputName.setError("Name is Required");
                  return;
              }

              if(email.isEmpty()){
                  inputEmail.setError("Email is Required");
                  return;
              }
              if(password.isEmpty()){
                  inputPassword.setError("Password is Required");
                  return;
              }
              if(password.length()<6){
                  inputPassword.setError("Password must be >=6 characters");
                  return;
              }
              if(conformPassword.isEmpty()){
                  inputConformPassword.setError("ConformPassword is Required");
                  return;


              } if(!conformPassword.equals(password)){
                    inputConformPassword.setError("password mismatch");
                    return;
                }

              progressBar.setVisibility(View.VISIBLE);

              fauth.createUserWithEmailAndPassword(email,password).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                  @Override
                  public void onComplete(@NonNull Task<AuthResult> task) {
                      if(task.isSuccessful()){
                          FirebaseUser fuser = fauth.getCurrentUser();
                          fuser.sendEmailVerification().addOnSuccessListener(new OnSuccessListener<Void>() {
                              @Override
                              public void onSuccess(Void unused) {

                                  Toast.makeText(SignUpActivity.this, "Registration Successful", Toast.LENGTH_SHORT).show();

                              }
                          }).addOnFailureListener(new OnFailureListener() {
                              @Override
                              public void onFailure(@NonNull Exception e) {
                                  Log.d(TAG, "onFailure: Email not sent" + e.getMessage());
                              }
                          });
                          Toast.makeText(SignUpActivity.this, "User Created", Toast.LENGTH_SHORT).show();
                          userId = fauth.getCurrentUser().getUid();
                          DocumentReference documentReference= fstore.collection("users").document(userId);
                          Map<String,Object> user = new HashMap<>();
                          user.put("name",inputName);
                          user.put("email",inputEmail);
                          documentReference.set(user).addOnSuccessListener(new OnSuccessListener<Void>() {
                              @Override
                              public void onSuccess(Void unused) {
                                  Log.d(TAG, "onSuccess: user profile is created for " + userId);
                              }
                          }).addOnFailureListener(new OnFailureListener() {
                              @Override
                              public void onFailure(@NonNull Exception e) {
                                  Log.d(TAG, "onFailure: " +e.toString());
                              }
                          });



                          startActivity(new Intent(SignUpActivity.this, MainActivity.class));
                      }
                      else {
                          Toast.makeText(SignUpActivity.this, " Please Enter valid Email", Toast.LENGTH_SHORT).show();
                      }
                  }
              });

            }
        });
    }
}