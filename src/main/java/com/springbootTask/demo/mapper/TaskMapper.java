package com.springbootTask.demo.mapper;

import com.springbootTask.demo.dto.TaskDto;
import com.springbootTask.demo.model.Task;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;


@Mapper
public interface TaskMapper {
    TaskMapper INSTANCE = Mappers.getMapper(TaskMapper.class);
    TaskDto toDto(Task task);


}
