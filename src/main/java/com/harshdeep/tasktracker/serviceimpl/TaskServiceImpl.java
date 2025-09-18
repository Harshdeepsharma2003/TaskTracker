package com.harshdeep.tasktracker.serviceimpl;

import com.harshdeep.tasktracker.entity.Task;
import com.harshdeep.tasktracker.repository.TaskRepo;
import com.harshdeep.tasktracker.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TaskServiceImpl implements TaskService {

    @Autowired
    private TaskRepo taskRepo;

    @Override
    @Transactional
    public void saveTask(Task task) {
    taskRepo.saveTask(task);
        System.out.println("After save in service, ID: " + task.getId());
    }

    @Override
    @Transactional
    public List<Task> getTasks() {
     return taskRepo.getTasks();
    }

    @Override
    @Transactional
    public Task getTask(int id) {
        return taskRepo.getTask(id);
    }

    @Override
    @Transactional
    public void deleteTask(int id) {
        taskRepo.deleteTask(id);
    }
}
