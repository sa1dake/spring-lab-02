
package com.example.electronicqueue.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Repository;

import com.example.electronicqueue.model.Queue;

@Repository
public class QueueRepositoryImpl implements QueueRepository {

    private final ConcurrentHashMap<Long, Queue> queues =
            new ConcurrentHashMap<>();

    private final AtomicLong idGenerator = new AtomicLong(1);

    @Override
    public List<Queue> findAll() {
        return new ArrayList<>(queues.values());
    }

    @Override
    public Optional<Queue> findById(Long id) {
        return Optional.ofNullable(queues.get(id));
    }

    @Override
    public Queue save(Queue queue) {

        if (queue.getId() == null) {
            queue.setId(idGenerator.getAndIncrement());
        }

        queues.put(queue.getId(), queue);

        return queue;
    }
}
