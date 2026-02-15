package com.example.notification.api;

import com.example.notification.model.Notification;
import java.util.List;

public interface NotificationApi {
    List<Notification> getAllNotifications();
}
