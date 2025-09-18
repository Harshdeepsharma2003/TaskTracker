package com.harshdeep.tasktracker.service;

import com.harshdeep.tasktracker.entity.Task;

import java.util.List;

public interface TaskService {

    void saveTask(Task task);
    List<Task> getTasks();
    Task getTask(int id);
    void deleteTask(int id);
}
