package org.microservice.taskservice.Repository;

import org.microservice.taskservice.Model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface TaskRepository extends JpaRepository<Task, Integer> {
    public List<Task> findByUserId(Integer userId);

    List<Task> findAllByUserId(Integer userId);
}