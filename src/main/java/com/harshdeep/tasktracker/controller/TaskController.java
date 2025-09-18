package com.harshdeep.tasktracker.controller;

import com.harshdeep.tasktracker.entity.Task;
import com.harshdeep.tasktracker.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/task")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @GetMapping("/list")
    public String listTasks(Model model) {
        try {
            List<Task> tasks = taskService.getTasks();
            model.addAttribute("tasks", tasks);
            System.out.println("Found " + tasks.size() + " tasks"); // Debug log
            return "listtask";
        } catch (Exception e) {
            System.err.println("Error loading tasks: " + e.getMessage());
            e.printStackTrace();
            model.addAttribute("error", "Unable to load tasks: " + e.getMessage());
            return "error"; // Create an error.jsp page
        }
    }

    @GetMapping("/showForm")
    public String showForm(Model model) {
        model.addAttribute("task", new Task());
        return "addtask";
    }

    @PostMapping("/saveTask")
    public String saveTask(@ModelAttribute("task") Task task) {
        try {
            taskService.saveTask(task);
            return "redirect:/task/list";
        } catch (Exception e) {
            System.err.println("Error saving task: " + e.getMessage());
            e.printStackTrace();
            return "redirect:/task/list?error=save_failed";
        }
    }

    @GetMapping("/delete")
    public String deleteTask(@RequestParam("taskId") int id) {
        try {
            taskService.deleteTask(id);
            return "redirect:/task/list";
        } catch (Exception e) {
            System.err.println("Error deleting task: " + e.getMessage());
            e.printStackTrace();
            return "redirect:/task/list?error=delete_failed";
        }
    }

    // Test endpoint to check if controller is accessible
    @GetMapping("/test")
    @ResponseBody
    public String test() {
        return "TaskController is working! Task service is: " +
                (taskService != null ? "initialized" : "null");
    }
}