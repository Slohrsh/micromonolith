package com.example.notification.service;

import com.example.notification.model.Notification;
import com.example.notification.usecase.GetNotificationsUseCase;
import com.example.notification.usecase.InventoryReservedListener;
import com.example.notification.usecase.NotificationRepository;
import com.example.notification.usecase.SendNotificationUseCase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.time.Instant;
import java.util.List;
import java.util.UUID;
import java.util.logging.Logger;

@ApplicationScoped
public class NotificationServiceImpl
        implements SendNotificationUseCase, GetNotificationsUseCase, InventoryReservedListener {

    private static final Logger LOG = Logger.getLogger(NotificationServiceImpl.class.getName());

    @Inject
    NotificationRepository notificationRepository;

    @Override
    public void onInventoryReserved(String orderId, String productId, int reservedQuantity) {
        String message = String.format(
                "Inventory reserved: %d units of %s for order %s",
                reservedQuantity, productId, orderId);

        LOG.info("Processing inventory-reserved for order " + orderId);
        sendNotification(orderId, message);
    }

    @Override
    public void sendNotification(String orderId, String message) {
        Notification notification = new Notification(
                UUID.randomUUID().toString(), orderId, message, Instant.now());
        notificationRepository.save(notification);
        LOG.info("Notification created: " + message);
    }

    @Override
    public List<Notification> getAllNotifications() {
        return notificationRepository.findAll();
    }
}
