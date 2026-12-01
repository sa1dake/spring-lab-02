
package com.example.electronicqueue.model;

import java.util.ArrayList;
import java.util.List;

public class Queue {

    private Long id;
    private String name;
    private String ownerName;
    private boolean open;
    private List<QueueEntry> entries = new ArrayList<>();

    public Queue() {
    }

    public Queue(Long id, String name, String ownerName) {
        this.id = id;
        this.name = name;
        this.ownerName = ownerName;
        this.open = true;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public boolean isOpen() {
        return open;
    }

    public void setOpen(boolean open) {
        this.open = open;
    }

    public List<QueueEntry> getEntries() {
        return entries;
    }

    public void setEntries(List<QueueEntry> entries) {
        this.entries = entries;
    }
}
