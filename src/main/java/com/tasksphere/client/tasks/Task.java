package com.tasksphere.client.tasks;

public class Task {
    public int id;
    public String title;
    public String description;
    public String status;

    public Task() {
    }

    public Task(int id, String title, String description, String status) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = status;
    }
}
