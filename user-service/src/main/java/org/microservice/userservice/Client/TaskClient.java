package org.microservice.userservice.Client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@FeignClient(name="task-service")
public interface TaskClient {

    @GetMapping("api/tasks/user-tasks")
    public List<Map<String, Object>> userTasks(@RequestParam(name="userId") Integer userId);

    @PatchMapping("api/tasks/remove-assigned/{id}")
    public ResponseEntity<String> removeAssigned(@PathVariable Integer id);

    @PutMapping("api/tasks/remove-user/{userId}")
    public ResponseEntity<Boolean> removeUserFromTasks(@PathVariable Integer userId);
}