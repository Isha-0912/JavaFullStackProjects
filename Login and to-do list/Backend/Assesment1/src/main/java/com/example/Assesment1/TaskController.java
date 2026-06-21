package com.example.Assesment1;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class TaskController {
    private final TaskRepository repo;

    public TaskController (TaskRepository repo){
        this.repo=repo;
    }

    @GetMapping("/hello")
    public String sayHello() {
        List<Task> all = repo.findAll();
        if (all.isEmpty()) {
            return "You have not added any task";
        }
        return all.get(0).getTask();
    }
    @PostMapping("/task")
    public String addTask(@RequestBody Task t){
        repo.save(t);
        return t.getTask();
    }
    @GetMapping("/task")
    public List<Task> viewTask(){
        return repo.findAll();
    }
}
