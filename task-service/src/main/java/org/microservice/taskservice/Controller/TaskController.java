package org.microservice.taskservice.Controller;


import lombok.RequiredArgsConstructor;
import org.microservice.taskservice.DTO.TaskDto;
import org.microservice.taskservice.Service.TaskService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService service;

    @GetMapping
    public List<TaskDto> all() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public TaskDto byId(@PathVariable Integer id) {
        return service.findById(id);
    }

    @PostMapping("/save")
    public TaskDto create(@RequestBody TaskDto taskDto) {
        return service.create(taskDto);
    }

    @GetMapping("/{taskId}/taskOwner")
    public Map<String, Object> taskOwner(@PathVariable(name = "taskId") Integer id) {
        return service.getOwner(id);
    }

    @GetMapping("/user-tasks")
    public List<TaskDto> userTasks(@RequestParam(name = "userId") Integer userId) {

        return service.findByUserId(userId);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.status(200).build();
    }

    @PatchMapping("/{id}")
    public TaskDto updateTask(@PathVariable Integer id, @RequestBody TaskDto taskDto) {
        return service.updateTask(id, taskDto);
    }


    @PatchMapping("/remove-assigned/{id}")
    public ResponseEntity<String> removeAssigned(@PathVariable Integer id) {
        TaskDto taskDto = service.removeAssigned(id);
        return ResponseEntity.status(200).body("Görev " + taskDto.getTitle() + "'nin ataması kaldırıldı");
    }

    @PutMapping("/remove-user/{userId}")
    public ResponseEntity<Boolean> removeUserFromTasks(@PathVariable Integer userId) {
        return ResponseEntity.ok(service.removeUserFromTasks(userId));
    }
}