package com.example.notification.usecase;

import com.example.notification.model.Notification;
import java.util.List;

public interface GetNotificationsUseCase {
    List<Notification> getAllNotifications();
}
