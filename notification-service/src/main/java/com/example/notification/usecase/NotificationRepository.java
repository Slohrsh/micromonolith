package com.example.notification.usecase;

import com.example.notification.model.Notification;
import java.util.List;

public interface NotificationRepository {
    void save(Notification notification);
    List<Notification> findAll();
}
