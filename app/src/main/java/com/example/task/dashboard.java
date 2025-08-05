package com.example.task;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class dashboard extends AppCompatActivity {

    private TextView pendingCountTextView;
    private TextView completedCountTextView;
    private TextView upcomingCountTextView;
    private RecyclerView recentTasksRecyclerView;
    private RecentTasksAdapter recentTasksAdapter;
    private Button allTasksButton;
    private Button pendingTasksButton;
    private Button completedTasksButton;
    private Button upcomingTasksButton;
    private ImageView settingsImageView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        pendingCountTextView = findViewById(R.id.pendingCountTextView);
        completedCountTextView = findViewById(R.id.completedCountTextView);
        upcomingCountTextView = findViewById(R.id.upcomingCountTextView);
        recentTasksRecyclerView = findViewById(R.id.recentTasksRecyclerView);
        allTasksButton = findViewById(R.id.allTasksButton);
        pendingTasksButton = findViewById(R.id.pendingTasksButton);
        completedTasksButton = findViewById(R.id.completedTasksButton);
        upcomingTasksButton = findViewById(R.id.upcomingTasksButton);
        settingsImageView = findViewById(R.id.imageViewSettings);

        // Sample data for task counts (replace with your actual data fetching logic)
        int pendingTasks = 5;
        int completedTasks = 8;
        int upcomingTasks = 3;

        pendingCountTextView.setText(String.valueOf(pendingTasks));
        completedCountTextView.setText(String.valueOf(completedTasks));
        upcomingCountTextView.setText(String.valueOf(upcomingTasks));

        // Sample data for recent tasks (replace with your actual data fetching logic)
        List<Task> recentTaskList = new ArrayList<>();
        recentTaskList.add(new Task("Create App Icon", "Design and export in multiple sizes", "High"));
        recentTaskList.add(new Task("Implement User Auth", "Integrate Firebase Auth", "Medium"));
        recentTaskList.add(new Task("Design Dashboard UI", "Sketch wireframes", "High"));

        recentTasksRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        recentTasksAdapter = new RecentTasksAdapter(recentTaskList);
        recentTasksRecyclerView.setAdapter(recentTasksAdapter);

        allTasksButton.setOnClickListener(v -> {
            Intent intent = new Intent(dashboard.this, AllTasksActivity.class);
            startActivity(intent);
        });

        pendingTasksButton.setOnClickListener(v -> {
            Intent intent = new Intent(dashboard.this, pendingtasks.class);
            startActivity(intent);
        });

        completedTasksButton.setOnClickListener(v -> {
            Intent intent = new Intent(dashboard.this, completedtasks.class);
            startActivity(intent);
        });

        upcomingTasksButton.setOnClickListener(v -> {
            Intent intent = new Intent(dashboard.this, UpcomingTasks.class);
            startActivity(intent);
        });

        settingsImageView.setOnClickListener(v -> {
            Intent intent = new Intent(dashboard.this, settings.class);
            startActivity(intent);
        });
    }

    // Define a simple Task data model (you might have a more comprehensive one)
    public static class Task {
        public String title;
        public String description;
        public String priority;

        public Task(String title, String description, String priority) {
            this.title = title;
            this.description = description;
            this.priority = priority;
        }

        public String getTitle() {
            return title;
        }

        public String getDescription() {
            return description;
        }

        public String getPriority() {
            return priority;
        }
    }
}