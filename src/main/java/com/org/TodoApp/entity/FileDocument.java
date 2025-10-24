package com.org.TodoApp.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "files")
public class FileDocument {

    @Id
    private String id;
    private String name;
    private String type;
    private long size;
    private byte[] fileData;

    public FileDocument() {}

    public FileDocument(String name, String type, long size, byte[] fileData) {
        this.name = name;
        this.type = type;
        this.size = size;
        this.fileData = fileData;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public long getSize() { return size; }
    public void setSize(long size) { this.size = size; }

    public byte[] getFileData() { return fileData; }
    public void setFileData(byte[] fileData) { this.fileData = fileData; }
}
