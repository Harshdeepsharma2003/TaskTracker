package com.harshdeep.tasktracker.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class DebugController {

    @RequestMapping("/debug")
    @ResponseBody
    public String debug() {
        return "<h1>Spring MVC is working!</h1>" +
                "<p><a href='/tasktracker/task/list'>Go to Task List</a></p>" +
                "<p><a href='/tasktracker/task/showForm'>Add New Task</a></p>";
    }

    @RequestMapping("/health")
    @ResponseBody
    public String health() {
        return "Application is healthy!";
    }
}