package com.example.monolith.notification.infra;

import com.example.notification.api.NotificationApi;
import com.example.notification.model.Notification;
import com.example.notification.usecase.GetNotificationsUseCase;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/notifications")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class RestNotificationResource implements NotificationApi {

    @Inject
    GetNotificationsUseCase getNotificationsUseCase;

    @GET
    @Override
    public List<Notification> getAllNotifications() {
        return getNotificationsUseCase.getAllNotifications();
    }
}
