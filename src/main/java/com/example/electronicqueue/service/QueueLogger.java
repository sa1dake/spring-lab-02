
package com.example.electronicqueue.service;

import org.springframework.stereotype.Component;

@Component
public class QueueLogger {

    public void log(String message) {
        System.out.println("[QUEUE LOG] " + message);
    }
}
