package com.example.task; // Replace with your actual package name

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class settings extends AppCompatActivity {

    private LinearLayout changePasswordOption;
    private LinearLayout privacyOption;
    private LinearLayout themeOption;
    private LinearLayout languageOption;
    private Switch emailNotificationsSwitch;
    private Switch pushNotificationsSwitch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_setting); // Ensure your layout file is named activity_settings.xml

        // Initialize views
        changePasswordOption = findViewById(R.id.changePasswordOption);
        privacyOption = findViewById(R.id.privacyOption);
        themeOption = findViewById(R.id.themeOption);
        languageOption = findViewById(R.id.languageOption);
        emailNotificationsSwitch = findViewById(R.id.emailNotificationsSwitch);
        pushNotificationsSwitch = findViewById(R.id.pushNotificationsSwitch);

        // Set onClickListeners for the options
        changePasswordOption.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Implement action for Change Password
                Toast.makeText(settings.this, "Change Password Clicked", Toast.LENGTH_SHORT).show();
                // You would typically start a new activity or show a dialog here
            }
        });

        privacyOption.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Implement action for Privacy Settings
                Toast.makeText(settings.this, "Privacy Settings Clicked", Toast.LENGTH_SHORT).show();
                // You would typically start a new activity or show a dialog here
            }
        });

        themeOption.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Implement action for Theme selection
                Toast.makeText(settings.this, "Theme Clicked", Toast.LENGTH_SHORT).show();
                // You might show a dialog or navigate to a theme selection activity
            }
        });

        languageOption.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Implement action for Language selection
                Toast.makeText(settings.this, "Language Clicked", Toast.LENGTH_SHORT).show();
                // You might show a dialog or navigate to a language selection activity
            }
        });

        // Set listeners for the switches (you can save the state or perform actions here)
        emailNotificationsSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            Toast.makeText(settings.this, "Email Notifications: " + (isChecked ? "On" : "Off"), Toast.LENGTH_SHORT).show();
            // Implement logic to save the email notification preference
        });

        pushNotificationsSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            Toast.makeText(settings.this, "Push Notifications: " + (isChecked ? "On" : "Off"), Toast.LENGTH_SHORT).show();
            // Implement logic to save the push notification preference
        });
    }
}