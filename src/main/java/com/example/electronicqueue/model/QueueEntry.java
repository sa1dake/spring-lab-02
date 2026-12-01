
package com.example.electronicqueue.model;

public class QueueEntry {

    private Long id;
    private String username;
    private int position;

    public QueueEntry() {
    }

    public QueueEntry(Long id, String username, int position) {
        this.id = id;
        this.username = username;
        this.position = position;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int position) {
        this.position = position;
    }
}
