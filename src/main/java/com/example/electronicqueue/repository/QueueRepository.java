
package com.example.electronicqueue.repository;

import java.util.List;
import java.util.Optional;

import com.example.electronicqueue.model.Queue;

public interface QueueRepository {

    List<Queue> findAll();

    Optional<Queue> findById(Long id);

    Queue save(Queue queue);
}
