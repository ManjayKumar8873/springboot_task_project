package com.springbootTask.demo.model;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.*;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Task {
    private String id;
    private String name;
    private String assignedTo;
    private LocalDate startDate;
    private boolean completed;
    private TaskStatus status;
    private Priority priority;

    private List<String> comments = new ArrayList<>();
    private List<String> activityLog = new ArrayList<>();

    public void addActivity(String activity){
        activityLog.add(LocalDate.now() + ":" + activity);
    }

//    public List<String> getActivityLog() {
//        return activityLog;
//    }
//
//    public void setActivityLog(List<String> activityLog){
//        this.activityLog = activityLog;
//    }

    public void addComment(String comment){
        comments.add(LocalDate.now() + ":" + comment);
    }
}
