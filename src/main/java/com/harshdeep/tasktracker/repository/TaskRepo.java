package com.harshdeep.tasktracker.repository;

import com.harshdeep.tasktracker.entity.Task;

import java.util.List;

public interface TaskRepo {

    void saveTask(Task task);
    List<Task> getTasks();
    Task getTask(int id);
    void deleteTask(int id);
}
