package com.org.TodoApp.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "TodoTask")
public class TodoTask {
    @Id
    private String id;
    private String task;

//    file data
    private String fileName;
    private String fileType;
    private byte[] fileData;

//    mapping
    @DBRef
    @JsonBackReference
    private TodoEntity user;
}
