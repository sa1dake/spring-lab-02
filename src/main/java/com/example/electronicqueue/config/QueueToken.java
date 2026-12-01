
package com.example.electronicqueue.config;

import java.util.UUID;

public class QueueToken {

    private final String token;

    public QueueToken() {
        this.token = UUID.randomUUID().toString().substring(0, 8);
    }

    public String getToken() {
        return token;
    }
}
