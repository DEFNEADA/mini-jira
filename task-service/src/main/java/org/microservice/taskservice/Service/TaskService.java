package org.microservice.taskservice.Service;

import lombok.RequiredArgsConstructor;
import org.microservice.taskservice.Client.UserClient;
import org.microservice.taskservice.Converter.TaskConverter;
import org.microservice.taskservice.DTO.TaskDto;
import org.microservice.taskservice.Model.Task;
import org.microservice.taskservice.NotAssigned;
import org.microservice.taskservice.Repository.TaskRepository;
import org.microservice.taskservice.notFoundException;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Map;


@Service
@RequiredArgsConstructor
public class TaskService {

    private final UserClient userClient;

    private final TaskRepository repository;


    public Map<String, Object> getOwner(Integer id) {

        Task task = repository.findById(id).orElseThrow(() -> new notFoundException("task bulunamadı"));

        System.out.println("userId: " + task.getUserId());

        if (task.getUserId() == null) {

            throw new NotAssigned("Herhangi bir kullanıcıya atanmadı");

        }

        return userClient.byId(task.getUserId());

    }

    public List<TaskDto> findAll() {

        return repository.findAll().stream()
                .map(TaskConverter::toDto)
                .toList();
    }

    public TaskDto findById(Integer id) {

        Task task = repository.findById(id).orElseThrow(() -> new notFoundException("task bulunamadı"));
        TaskDto taskDto = new TaskDto();

        taskDto.setId(task.getId());
        taskDto.setTitle(task.getTitle());
        taskDto.setUserId(task.getUserId());

        return taskDto;
    }

    public TaskDto create(TaskDto taskDto) {

        Task task = TaskConverter.toEntity(taskDto);

        try {

            userClient.byId(task.getUserId());

        } catch (notFoundException ex) {

            throw new notFoundException("user bulunamadı");

        }

        Task savedTask = repository.save(task);

        return TaskConverter.toDto(savedTask);

    }

    public void delete(Integer id) {
        repository.findById(id)
                .orElseThrow(() -> new notFoundException("task not found"));

        repository.deleteById(id);
    }

    public TaskDto updateTask(Integer id, TaskDto taskDto) {

        Task task = repository.findById(id).orElseThrow(() -> new notFoundException("task not found"));

        if (taskDto.getDone() != null) {
            task.setDone(taskDto.getDone());
        }

        if (taskDto.getTitle() != null) {
            task.setTitle(taskDto.getTitle());
        }

        if (taskDto.getUserId() != null) {
            task.setUserId(taskDto.getUserId());
        }

        Task ResponseTask = repository.save(task);


        return TaskConverter.toDto(ResponseTask);


    }

    public TaskDto removeAssigned(Integer taskId) {
        Task task = repository.findById(taskId).orElseThrow(() -> new notFoundException("task not found"));

        if (task.getUserId() == null) {
            throw new NotAssigned("Herhangi bir kullanıcıya atanmadı");
        }

        task.setUserId(null);

        Task newTask = repository.save(task);


        return TaskConverter.toDto(newTask);
    }

    public List<TaskDto> findByUserId(Integer userId) {

        return repository.findByUserId(userId).stream().map(
                TaskConverter::toDto
        ).toList();

    }

    public Boolean removeUserFromTasks(Integer userId) {

        List<Task> tasks = repository.findAllByUserId(userId);

        tasks.forEach(task -> task.setUserId(null));
        repository.saveAll(tasks);

        return true;
    }
}