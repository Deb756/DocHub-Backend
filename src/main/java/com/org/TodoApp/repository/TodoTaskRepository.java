package com.org.TodoApp.repository;

import com.org.TodoApp.entity.TodoTask;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TodoTaskRepository extends MongoRepository<TodoTask,String> {
}
