package com.example.task; // Replace with your actual package name

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class RecentTasksAdapter extends RecyclerView.Adapter<RecentTasksAdapter.ViewHolder> {

    private List<dashboard.Task> taskList;

    public RecentTasksAdapter(List<dashboard.Task> taskList) {
        this.taskList = taskList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_recent_task, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        dashboard.Task task = taskList.get(position);
        holder.taskTitleTextView.setText(task.title);
        holder.taskDescriptionTextView.setText(task.description);
        holder.taskPriorityTextView.setText(task.priority);

        // You can add logic here to change the priority tag's appearance based on the priority value
        if (task.priority.equalsIgnoreCase("High")) {
            holder.taskPriorityTextView.setBackgroundResource(R.drawable.rounded_priority_high);
        } else if (task.priority.equalsIgnoreCase("Medium")) {
            holder.taskPriorityTextView.setBackgroundResource(R.drawable.rounded_priority_medium); // Create this drawable
        } else if (task.priority.equalsIgnoreCase("Low")) {
            holder.taskPriorityTextView.setBackgroundResource(R.drawable.rounded_priority_low); // Create this drawable
        }
    }

    @Override
    public int getItemCount() {
        return taskList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView taskTitleTextView;
        TextView taskDescriptionTextView;
        TextView taskPriorityTextView;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            taskTitleTextView = itemView.findViewById(R.id.taskTitleTextView);
            taskDescriptionTextView = itemView.findViewById(R.id.taskDescriptionTextView);
            taskPriorityTextView = itemView.findViewById(R.id.taskPriorityTextView);
        }
    }
}