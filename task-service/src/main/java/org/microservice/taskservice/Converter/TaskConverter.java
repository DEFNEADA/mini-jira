package org.microservice.taskservice.Converter;

import org.microservice.taskservice.DTO.TaskDto;
import org.microservice.taskservice.Model.Task;

public class TaskConverter {

    public static TaskDto toDto(Task task) {
        TaskDto taskDto = new TaskDto();

        taskDto.setId(task.getId());
        taskDto.setDone(task.getDone());
        taskDto.setTitle(task.getTitle());
        taskDto.setUserId(task.getUserId());
        return taskDto;
    }

    public static Task toEntity(TaskDto taskDto) {
        Task newTask = new Task();

        newTask.setId(taskDto.getId());
        newTask.setDone(taskDto.getDone());
        newTask.setTitle(taskDto.getTitle());
        newTask.setUserId(taskDto.getUserId());
        return newTask;
    }
}
