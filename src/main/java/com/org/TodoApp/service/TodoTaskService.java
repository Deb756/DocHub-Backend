package com.org.TodoApp.service;

import com.org.TodoApp.entity.TodoEntity;
import com.org.TodoApp.entity.TodoTask;
import com.org.TodoApp.repository.TodoTaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class TodoTaskService {

    @Autowired
    TodoTaskRepository taskRepo;

    @Autowired
    TodoUserService userService;

    public TodoTask saveTask(String userName, TodoTask task, MultipartFile file) {
        TodoEntity user = userService.findUserByName(userName);
        if (user == null) return null;
        try {
            if (file != null && !file.isEmpty()) {
                task.setFileName(file.getOriginalFilename());
                task.setFileType(file.getContentType());
                task.setFileData(file.getBytes());
            }
        } catch (IOException e) {
            throw new RuntimeException("File upload failed: " + e.getMessage());
        }
        task.setUser(user);
        TodoTask saveTask = taskRepo.save(task);
        user.getTasks().add(saveTask);
        userService.saveUser(user);
        return saveTask;
    }

    public TodoTask updateTask(String userName, String taskId, TodoTask task, MultipartFile file) {
        TodoEntity user = userService.findUserByName(userName);
        if (user == null) return null;
        TodoTask existingTask = user.getTasks()
                .stream()
                .filter(e -> e.getId().equals(taskId))
                .findFirst()
                .orElse(null);

        if (existingTask == null) return null;
//        task.setId(taskId);
        if (task.getTask() != null) existingTask.setTask(task.getTask());
        try {
            if (file != null && !file.isEmpty()) {
                existingTask.setFileName(file.getOriginalFilename());
                existingTask.setFileType(file.getContentType());
                existingTask.setFileData(file.getBytes());
            }
        } catch (IOException e) {
            throw new RuntimeException("File upload failed: " + e.getMessage());
        }
        task.setUser(user);
        TodoTask updatedTask = taskRepo.save(existingTask);
        userService.saveUser(user);
        return updatedTask;
    }


    //getting all tasks
    public List<TodoTask> getAllTask() {
        return taskRepo.findAll();
    }

    // deleting tasks
    public boolean deleteTask(String userName, String taskId) {
        TodoEntity user = userService.findUserByName(userName);
        if (user == null) return false;
        boolean b = user.getTasks().removeIf(e -> e.getId().equals(taskId));
        if (!b) return false;
        taskRepo.deleteById(taskId);
        userService.saveUser(user);
        return true;
    }

    //
    //    adding to cart function
    public boolean addTaskToCart(String userName, String taskId) {
        TodoEntity user = userService.findUserByName(userName);
        if (user == null) return false;

        if (!taskRepo.existsById(taskId)) return false;

        if (!user.getCart().contains(taskId)) {
            user.getCart().add(taskId);
            userService.saveUser(user);
        }
        return true;
    }

    //
    //    fetching tasks in cart
    public List<TodoTask> getCartTasks(String userName) {
        TodoEntity user = userService.findUserByName(userName);
        if (user == null || user.getCart().isEmpty()) return Collections.emptyList();

        List<TodoTask> validTasks = taskRepo.findAllById(user.getCart());
        Set<String> validIds = validTasks.stream().map(TodoTask::getId).collect(Collectors.toSet());

        // Remove invalid IDs from the cart
        List<String> oldCart = new ArrayList<>(user.getCart());
        oldCart.removeIf(id -> !validIds.contains(id));

        // so to save(user) will apply the changes on UserObj (Remove happen here)
        if (!oldCart.equals(user.getCart())) {
            user.setCart(oldCart);
            userService.saveUser(user);
        }

        return validTasks;
    }

    //
//        removing from cart function
    public boolean removeTaskFromCart(String userName, String taskId) {
        TodoEntity userByName = userService.findUserByName(userName);
        if (userByName == null) return false;
        boolean b = userByName.getCart().removeIf(e -> e.equals(taskId));
        if (!b) return false;
        userService.saveUser(userByName);
        return true;
    }
}
