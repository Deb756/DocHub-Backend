package com.org.TodoApp.service;

import com.org.TodoApp.entity.TodoEntity;
import com.org.TodoApp.entity.TodoTask;
import com.org.TodoApp.repository.TodoUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class TodoUserService {
    @Autowired
    TodoUserRepository userRepo;

    public String saveUser(TodoEntity usr) {
        usr.setTime(Instant.now());
        TodoEntity saveUsr = userRepo.save(usr);
        return saveUsr.getId();
    }

    public TodoEntity findUserByName(String usetName) {
        return userRepo.findUserByName(usetName);
    }

    public List<TodoEntity> getAllUser() {
        return userRepo.findAll();
    }

    public List<TodoTask> getAllTodos() {
        List<TodoTask> allTodo = new ArrayList<>();
        List<TodoEntity> users = getAllUser();
        if (users == null) return allTodo;
        for (TodoEntity e : users) {
            allTodo.addAll(e.getTasks());
        }
        return allTodo;
    }

    public TodoEntity updateUserById(String userId, TodoEntity user) {
        return userRepo.findById(userId).map(existingUser -> {
            if (user.getName() != null) {
                existingUser.setName(user.getName());
            }
            if (user.getEmail() != null) {
                existingUser.setEmail(user.getEmail());
            }
            if (user.getPassword() != null) {
                existingUser.setPassword(user.getPassword());
            }

            existingUser.setTime(Instant.now());
            return userRepo.save(existingUser);
        }).orElse(null);
    }

    public boolean deleteUserById(String userId) {
        if (!userRepo.existsById(userId)) return false;

        userRepo.deleteById(userId);
        return true;
    }

}
