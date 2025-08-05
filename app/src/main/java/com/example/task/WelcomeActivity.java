package com.example.task; // Change this to your actual package name

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class WelcomeActivity extends AppCompatActivity {

    private Button buttonLogin;
    private Button buttonSignUp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome); // Ensure your layout file is named activity_welcome.xml

        buttonLogin = findViewById(R.id.buttonLogin);
        buttonSignUp = findViewById(R.id.buttonSignUp);

        buttonLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start Login Activity
                Intent intent = new Intent(WelcomeActivity.this, com.example.task.LoginActivity.class); // Replace LoginActivity.class with your actual Login Activity class
                startActivity(intent);
            }
        });

        buttonSignUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start Sign Up Activity
                Intent intent = new Intent(WelcomeActivity.this, com.example.task.SignupActivity.class); // Replace SignUpActivity.class with your actual Sign Up Activity class
                startActivity(intent);
            }
        });
    }
}