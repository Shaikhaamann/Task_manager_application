// AddNewTaskActivity.java
package com.example.task;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;

public class addtasks extends AppCompatActivity {

    private TextInputEditText titleEditText;
    private TextInputEditText descriptionEditText;
    private TextInputEditText dueDateEditText;
    private RadioGroup priorityRadioGroup;
    private Button submitButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_addtasks);

        titleEditText = findViewById(R.id.textInputEditTextTitle);
        descriptionEditText = findViewById(R.id.textInputEditTextDescription);
        dueDateEditText = findViewById(R.id.textInputEditTextDueDate);
        priorityRadioGroup = findViewById(R.id.priorityRadioGroup);
        submitButton = findViewById(R.id.materialButtonSubmit);

        dueDateEditText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(addtasks.this, "Date Picker will be implemented here", Toast.LENGTH_SHORT).show();
            }
        });

        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String title = titleEditText.getText().toString().trim();
                String description = descriptionEditText.getText().toString().trim();
                String dueDate = dueDateEditText.getText().toString().trim();
                String priority = getSelectedPriority();

                if (title.isEmpty()) {
                    titleEditText.setError("Title is required");
                    return;
                }

                Task newTask = new Task(title, description, priority);
                TaskListManager.addTask(newTask); // Add the task to the shared list

                Toast.makeText(addtasks.this, "Task Added!\nTitle: " + title + "\nPriority: " + priority, Toast.LENGTH_SHORT).show();

                setResult(RESULT_OK);
                finish();
            }
        });
    }

    private String getSelectedPriority() {
        int selectedRadioButtonId = priorityRadioGroup.getCheckedRadioButtonId();
        if (selectedRadioButtonId != -1) {
            RadioButton selectedRadioButton = findViewById(selectedRadioButtonId);
            return selectedRadioButton.getText().toString();
        } else {
            return "Low"; // Default priority if none is selected
        }
    }
}