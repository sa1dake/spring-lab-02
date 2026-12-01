
package com.example.electronicqueue.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.electronicqueue.config.QueueSettings;
import com.example.electronicqueue.config.QueueToken;
import com.example.electronicqueue.model.Queue;
import com.example.electronicqueue.model.QueueEntry;
import com.example.electronicqueue.repository.QueueRepository;

@Service
public class QueueService {

    private final QueueRepository repository;
    private final QueueSettings settings;
    private final ObjectProvider<QueueToken> tokenProvider;

    private final AtomicLong entryIdGenerator = new AtomicLong(1);

    private QueueLogger logger;

    // Constructor Injection
    public QueueService(
            QueueRepository repository,
            QueueSettings settings,
            ObjectProvider<QueueToken> tokenProvider) {

        this.repository = repository;
        this.settings = settings;
        this.tokenProvider = tokenProvider;
    }

    // Setter Injection
    @Autowired
    public void setLogger(QueueLogger logger) {
        this.logger = logger;
    }

    public List<Queue> getAllQueues() {
        List<Queue> result = repository.findAll();

        result.sort(Comparator.comparing(Queue::getId));

        return result;
    }

    public Queue createQueue(String name, String ownerName) {

        validateText(name, "Назва черги");
        validateText(ownerName, "Ім'я власника");

        Queue queue = new Queue(null, name, ownerName);

        repository.save(queue);

        QueueToken token = tokenProvider.getObject();

        logger.log("Створено чергу: " + name
                + ", код: " + token.getToken());

        return queue;
    }

    public void joinQueue(Long queueId, String username) {

        validateText(username, "Ім'я користувача");

        Queue queue = getQueue(queueId);

        if (!queue.isOpen()) {
            throw new IllegalArgumentException("Черга закрита!");
        }

        if (queue.getEntries().size() >= settings.getMaxQueueSize()) {
            throw new IllegalArgumentException("Черга заповнена!");
        }

        boolean alreadyJoined = queue.getEntries().stream()
                .anyMatch(e -> e.getUsername().equalsIgnoreCase(username));

        if (alreadyJoined) {
            throw new IllegalArgumentException(
                    "Цей користувач вже записаний у чергу!");
        }

        int position = queue.getEntries().size() + 1;

        QueueEntry entry = new QueueEntry(
                entryIdGenerator.getAndIncrement(),
                username,
                position
        );

        queue.getEntries().add(entry);

        repository.save(queue);

        logger.log(username + " приєднався до черги " + queue.getName());
    }

    public int getPosition(Long queueId, String username) {

        Queue queue = getQueue(queueId);

        return queue.getEntries().stream()
                .filter(e -> e.getUsername().equalsIgnoreCase(username))
                .map(QueueEntry::getPosition)
                .findFirst()
                .orElse(-1);
    }

    public void callNext(Long queueId, String ownerName) {

        Queue queue = getQueue(queueId);

        checkOwner(queue, ownerName);

        if (queue.getEntries().isEmpty()) {
            throw new IllegalArgumentException("Черга порожня!");
        }

        QueueEntry next = queue.getEntries().remove(0);

        updatePositions(queue);

        repository.save(queue);

        logger.log("Викликано користувача: " + next.getUsername());
    }

    public void removeUser(Long queueId, String ownerName, String username) {

        Queue queue = getQueue(queueId);

        checkOwner(queue, ownerName);

        boolean removed = queue.getEntries().removeIf(
                e -> e.getUsername().equalsIgnoreCase(username)
        );

        if (!removed) {
            throw new IllegalArgumentException(
                    "Користувача не знайдено у черзі!");
        }

        updatePositions(queue);

        repository.save(queue);

        logger.log("Видалено користувача: " + username);
    }

    public void closeQueue(Long queueId, String ownerName) {

        Queue queue = getQueue(queueId);

        checkOwner(queue, ownerName);

        queue.setOpen(false);

        repository.save(queue);

        logger.log("Чергу закрито: " + queue.getName());
    }

    private Queue getQueue(Long id) {

        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Чергу не знайдено!"
                ));
    }

    private void checkOwner(Queue queue, String ownerName) {

        if (ownerName == null ||
                !queue.getOwnerName().equalsIgnoreCase(ownerName.trim())) {

            throw new IllegalArgumentException(
                    "Неправильне ім'я власника черги!"
            );
        }
    }

    private void updatePositions(Queue queue) {

        List<QueueEntry> entries = queue.getEntries();

        for (int i = 0; i < entries.size(); i++) {
            entries.get(i).setPosition(i + 1);
        }
    }

    private void validateText(String value, String fieldName) {

        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    fieldName + " не може бути порожнім!"
            );
        }
    }
}
