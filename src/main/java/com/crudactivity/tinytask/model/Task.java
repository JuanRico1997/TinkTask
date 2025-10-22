package com.crudactivity.tinytask.model;

public class Task {
    private Long id;
    private String title;
    private Boolean done;

    public Task() {}

    public Task(String title, Boolean done) {
        this.title = title;
        this.done = done;
    }

    // Getters y setters


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Boolean getDone() {
        return done;
    }

    public void setDone(Boolean done) {
        this.done = done;
    }
}
