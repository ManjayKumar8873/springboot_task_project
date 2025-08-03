package com.springbootTask.demo.controller;

import com.springbootTask.demo.dto.CreateTaskRequest;
import com.springbootTask.demo.dto.TaskDto;
import com.springbootTask.demo.model.Priority;
import com.springbootTask.demo.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;


import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @PostMapping("/assign")
    public TaskDto create(@RequestBody CreateTaskRequest request){
        return taskService.createTask(request);
    }

    @PatchMapping
    public void reassign(@PathVariable  String id, @RequestParam String newAssigneeId){
        taskService.reassignTask(id, newAssigneeId);
    }

    @GetMapping
    public List<TaskDto> getTasks(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)LocalDate from,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)LocalDate to){
        return taskService.getTasks(from, to);
    }

    @PatchMapping("/{id}/priority")
    public void updatePriority(@PathVariable String id, @RequestParam Priority priority){
        taskService.updatePriority(id, priority);

    }

    @GetMapping("/priority/{priority}")
    public List<TaskDto> getByPriority(@PathVariable Priority priority){
        return taskService.getTasksByPriority(priority);
    }

    @PostMapping("/{id}/comment")
    public void comment(@PathVariable String id, @RequestBody String comment){
        taskService.addComment(id, comment);
    }

    @GetMapping("/{id}")
    public TaskDto getDetails(@PathVariable String id){
        return taskService.getTaskDetails(id);
    }
}
