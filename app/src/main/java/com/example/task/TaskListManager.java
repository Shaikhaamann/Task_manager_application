// TaskListManager.java
package com.example.task;

import java.util.ArrayList;
import java.util.List;

public class TaskListManager {
    private static List<Task> taskList = new ArrayList<>();

    public static List<Task> getTaskList() {
        return taskList;
    }

    public static void addTask(Task task) {
        taskList.add(task);
    }
}