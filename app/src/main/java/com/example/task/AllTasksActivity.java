// AllTasksActivity.java
package com.example.task;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

public class AllTasksActivity extends AppCompatActivity {

    private static final int ADD_TASK_REQUEST_CODE = 123; // Unique request code
    private Toolbar toolbar;
    private RecyclerView tasksRecyclerView;
    private TaskAdapter taskAdapter;
    private List<Task> taskList;
    private FloatingActionButton fabAddTask; // Declare the FloatingActionButton

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_all_tasks);

        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true); // For the back button

        tasksRecyclerView = findViewById(R.id.tasksRecyclerView);
        tasksRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Initialize your task list (replace with your actual data fetching)
        loadTaskList();

        // Find the Floating Action Button by its ID
        fabAddTask = findViewById(R.id.fabAddTask);

        // Set an OnClickListener on the Floating Action Button
        fabAddTask.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Intent to your Add New Task Activity
                Intent intent = new Intent(AllTasksActivity.this, addtasks.class);
                startActivityForResult(intent, ADD_TASK_REQUEST_CODE);
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == ADD_TASK_REQUEST_CODE && resultCode == RESULT_OK) {
            // A new task was added successfully
            // Refresh the task list
            loadTaskList();
        }
    }

    private void loadTaskList() {
        // Fetch the current task list from the manager
        taskList = TaskListManager.getTaskList();

        if (taskAdapter == null) {
            taskAdapter = new TaskAdapter(taskList);
            tasksRecyclerView.setAdapter(taskAdapter);
        } else {
            taskAdapter.setTaskList(taskList); // Update the adapter's data
        }
    }
}