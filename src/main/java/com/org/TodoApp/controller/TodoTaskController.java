package com.org.TodoApp.controller;

import com.org.TodoApp.entity.TodoEntity;
import com.org.TodoApp.entity.TodoTask;
import com.org.TodoApp.service.TodoTaskService;
import com.org.TodoApp.service.TodoUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("api/Todo/User/Task")
@CrossOrigin("http://localhost:5173")
public class TodoTaskController {

    @Autowired
    TodoTaskService taskService;

    @PostMapping("{userName}")
    public ResponseEntity<TodoTask> saveTask(@PathVariable String userName, @RequestParam String task, @RequestParam(value = "file", required = false) MultipartFile file) throws Exception {

        TodoTask todo = new TodoTask();
        todo.setTask(task);
        TodoTask savedTask = taskService.saveTask(userName, todo, file);
        return savedTask == null ? ResponseEntity.badRequest().body(null) : ResponseEntity.status(HttpStatus.CREATED).body(savedTask);
    }

    //    add to cart task
    @PostMapping("/Cart/{userName}/{taskId}")
    public ResponseEntity<Boolean> addToCart(@PathVariable("userName") String userName, @PathVariable("taskId") String taskId) {
        boolean added = taskService.addTaskToCart(userName, taskId);
        return added ? ResponseEntity.ok(true) : ResponseEntity.status(HttpStatus.NOT_FOUND).body(false);
    }

    //
    @GetMapping
    public ResponseEntity<List<TodoTask>> getAll() {
        List<TodoTask> tasks = taskService.getAllTask();
        if (tasks == null || tasks.isEmpty()) {
            return ResponseEntity.ok(Collections.emptyList());
        }
        return ResponseEntity.ok(tasks);
    }
    //

    //   getting task from cart
    @GetMapping("/Cart/{userName}")
    public ResponseEntity<List<TodoTask>> getAllCart(@PathVariable("userName") String userName) {
        List<TodoTask> tasks = taskService.getCartTasks(userName);
        if (tasks == null || tasks.isEmpty()) {
            return ResponseEntity.ok(Collections.emptyList());
        }
        return ResponseEntity.ok(tasks);
    }

    //
    @PutMapping("{userName}/{taskId}")
    public ResponseEntity<TodoTask> update(@PathVariable("userName") String userName, @PathVariable("taskId") String taskId, @RequestParam String task, @RequestParam(value = "file", required = false) MultipartFile file) throws Exception {
        TodoTask todo = new TodoTask();
        todo.setTask(task);
        TodoTask updatedTask = taskService.updateTask(userName, taskId, todo, file);
        return updatedTask == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(updatedTask);
    }

    //
    @DeleteMapping("{userName}/{taskId}")
    public ResponseEntity<String> delete(@PathVariable("userName") String userName, @PathVariable("taskId") String taskId) {
        boolean deletedTask = taskService.deleteTask(userName, taskId);
        return deletedTask ? ResponseEntity.ok("Task deleted successfully.") : ResponseEntity.status(HttpStatus.NOT_FOUND).body("Task not found or already deleted.");
    }

    //
    //  deleting task from Cart
    @DeleteMapping("/Cart/{userName}/{taskId}")
    public ResponseEntity<Boolean> removeFromCart(@PathVariable("userName") String userName, @PathVariable("taskId") String taskId) {
        boolean removed = taskService.removeTaskFromCart(userName, taskId);
        return removed ? ResponseEntity.ok(true) : ResponseEntity.status(HttpStatus.NOT_FOUND).body(false);
    }
}
