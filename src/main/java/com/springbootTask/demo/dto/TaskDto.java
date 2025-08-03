package com.springbootTask.demo.dto;

import com.springbootTask.demo.model.Priority;
import com.springbootTask.demo.model.TaskStatus;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
//@GeneratedValue(strategy = GenerationType.AUTO)
public class TaskDto {

    private String id;
    private String name;
    private String assignedTo;
    private LocalDate startDate;
    private boolean completed;
    private TaskStatus status;
    private Priority priority;
    private List<String> activityLog;
    private List<String> comments;

}
