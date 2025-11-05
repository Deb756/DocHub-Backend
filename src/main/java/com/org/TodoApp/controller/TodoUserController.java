package com.org.TodoApp.controller;

import com.org.TodoApp.entity.TodoEntity;
import com.org.TodoApp.entity.TodoTask;
import com.org.TodoApp.service.TodoUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/Todo/User")
@CrossOrigin("http://localhost:5173")
public class TodoUserController {
    @Autowired
    TodoUserService usrService;

    @PostMapping
    public ResponseEntity<String> save(@RequestBody TodoEntity usr) {
        return ResponseEntity.ok(usrService.saveUser(usr));
    }

    @GetMapping("{userName}")
    public ResponseEntity<TodoEntity> findByName(@PathVariable("userName") String userName) {
        TodoEntity user = usrService.findUserByName(userName);
        return user == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(user);
    }

    @GetMapping
    public ResponseEntity<List<TodoEntity>> getAll() {
        if (usrService.getAllUser() == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(usrService.getAllUser());
    }

    @GetMapping("/AllUsersTodo")
    public ResponseEntity<List<TodoTask>> getAllUsersTodo() {
        List<TodoTask> allTodo = usrService.getAllTodos();
        if (allTodo == null) return ResponseEntity.noContent().build();
        return ResponseEntity.ok(allTodo);
    }

    @PutMapping("{userId}")
    public ResponseEntity<TodoEntity> update(@PathVariable("userId") String userId, @RequestBody TodoEntity user) {
        TodoEntity usr = usrService.updateUserById(userId, user);
        return usr == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(usr);
    }

    @DeleteMapping("{userId}")
    public ResponseEntity<Boolean> delete(@PathVariable("userId") String userId) {
        boolean isUSer = usrService.deleteUserById(userId);
        return isUSer ? ResponseEntity.ok(true) : ResponseEntity.notFound().build();
    }
}
