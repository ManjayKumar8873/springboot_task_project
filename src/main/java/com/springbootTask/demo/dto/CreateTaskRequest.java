package com.springbootTask.demo.dto;

import com.springbootTask.demo.model.Priority;
import lombok.Data;
import lombok.Locked;

import java.time.LocalDate;

@Data
public class CreateTaskRequest {

    private String name;
    private String assignedTo;
    private LocalDate startDate;
    private Priority priority;

}
