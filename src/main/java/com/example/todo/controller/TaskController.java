package com.example.todo.controller;

import com.example.todo.model.Task;
import com.example.todo.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    @Autowired
    private TaskRepository taskRepository;

    @GetMapping
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    @PostMapping
    public List<Task> createTasks(@RequestBody List<Task> tasks) {
        return taskRepository.saveAll(tasks);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> getTask(@PathVariable Long id) {
        Optional<Task> task = taskRepository.findById(id);

        if (!task.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.ok(task.get());
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateTask(@PathVariable Long id, @RequestBody Task task) {
        Optional<Task> existingTask = taskRepository.findById(id);

        if (!existingTask.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Tarea no encontrada con ID: " + id);
        }

        task.setId(id);
        taskRepository.save(task);
        return ResponseEntity.ok("Tarea con ID " + id + " actualizada exitosamente.");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTask(@PathVariable Long id) {
        Optional<Task> existingTask = taskRepository.findById(id);

        if (!existingTask.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Tarea no encontrada con ID: " + id);
        }
        taskRepository.deleteById(id);
        return ResponseEntity.ok("Tarea con ID " + id + " eliminada exitosamente.");
    }
}
