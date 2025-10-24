package com.org.TodoApp.repository;

import com.org.TodoApp.entity.TodoEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TodoUserRepository extends MongoRepository<TodoEntity,String> {
    TodoEntity findUserByName(String userName);
}
