package com.example.monolith.notification.infra;

import com.example.notification.model.Notification;
import com.example.notification.usecase.NotificationRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@ApplicationScoped
public class InMemoryNotificationRepository implements NotificationRepository {

    private final List<Notification> store = new CopyOnWriteArrayList<>();

    @Override
    public void save(Notification notification) {
        store.add(notification);
    }

    @Override
    public List<Notification> findAll() {
        return new ArrayList<>(store);
    }
}
