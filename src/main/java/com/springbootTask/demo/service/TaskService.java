package com.springbootTask.demo.service;

import com.springbootTask.demo.dto.CreateTaskRequest;
import com.springbootTask.demo.dto.TaskDto;
import com.springbootTask.demo.mapper.TaskMapper;
import com.springbootTask.demo.model.Priority;
import com.springbootTask.demo.model.Task;
import com.springbootTask.demo.model.TaskStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;

@Service
public class TaskService {

    private final Map<String, Task> taskMap = new HashMap<>();
    private final TaskMapper mapper = TaskMapper.INSTANCE;


    public TaskDto createTask(CreateTaskRequest request){
        Task task = Task.builder()
                .id(UUID.randomUUID().toString())
                .name(request.getName())
                .assignedTo(request.getAssignedTo())
                .startDate(request.getStartDate())
                .completed(true)
                .status(TaskStatus.ACTIVE)
                .priority(request.getPriority())
                .build();

        task.addActivity("Task created By "+ request.getAssignedTo());
        taskMap.put(task.getId(), task);
        return mapper.toDto(task);
    }

    public void reassignTask(String taskId, String newAssigneeId){
        Task oldTask = taskMap.get(taskId);
        if(oldTask != null){
//            oldTask.setStatus(TaskStatus.CANCELLED);
            oldTask.addActivity("Reassigned to "+ newAssigneeId);
            Task newTask = Task.builder()
                    .id(UUID.randomUUID().toString())
                    .name(oldTask.getName())
                    .assignedTo(newAssigneeId)
                    .startDate(LocalDate.now())
                    .completed(false)
                    .status(TaskStatus.ACTIVE)
                    .priority(oldTask.getPriority())
                    .build();

            newTask.addActivity("Task created by reassignment");
            taskMap.put(newTask.getId(), newTask);
        }
    }

    public List<TaskDto> getTasks(LocalDate from, LocalDate to){
        return taskMap.values().stream()
                .filter(t -> t.getStatus() != TaskStatus.CANCELLED)
                .filter(t ->
                        (t.getStartDate().isAfter(from.minusDays(1)) && t.getStartDate().isBefore(to.plusDays(1)) || (t.getStartDate().isBefore(from) && !t.isCompleted()))
                )
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    public void updatePriority(String id, Priority priority){
        Task task = taskMap.get(id);

        if (task != null){
            task.setPriority(priority);
            task.addActivity("Task Priority updated" + priority);
        }
    }

    public List<TaskDto> getTasksByPriority(Priority priority){
        return taskMap.values().stream()
                .filter(t-> t.getPriority()== priority)
                .filter(t -> t.getStatus() != TaskStatus.CANCELLED)
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    public void addComment(String id, String comment){
        Task task = taskMap.get(id);
        if (task != null){
            task.addComment(comment);
            task.addActivity("Task comment added");
        }
    }

    public TaskDto getTaskDetails(String id){
        Task task = taskMap.get(id);
        return task != null ? mapper.toDto(task) : null;
    }

}
