package com.pfe.Docare.Service;

import com.pfe.Docare.Entite.Notification;

import java.util.List;

public interface NotificationService {
    Notification createNotification(String message, String type);

    List<Notification> getUnseenNotifications();//notification n ont pas encore lus

    void markAsSeen(Long notificationId);//changé le statut de notification lus

    List<Notification> getAllNotifications();
}
