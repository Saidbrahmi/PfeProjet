package com.pfe.Docare.Service;

import com.pfe.Docare.Entite.Notification;
import com.pfe.Docare.Repositorie.NotificationRepositorie;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
@Service


public class NotificationServiceImp implements NotificationService{

    @Autowired
    NotificationRepositorie notificationRepositorie;


    @Override
    public Notification createNotification(String message, String type) {
        Notification notification = new Notification();
        notification.setMessage(message);
        notification.setType(type);
        notification.setSeen(false);
        notification.setCreatedAt(LocalDateTime.now());

        Notification savedNotification = notificationRepositorie.save(notification);



        return savedNotification;
    }



    @Override
    public List<Notification> getUnseenNotifications() {
        return notificationRepositorie.findBySeenFalse();
    }

    @Override
    public void markAsSeen(Long notificationId) {
        Notification notification = notificationRepositorie.findById(notificationId)
                .orElseThrow(() -> new RuntimeException("Notification non trouvée"));
        notification.setSeen(true);
        notificationRepositorie.save(notification);
    }

    @Override
    public List<Notification> getAllNotifications() {
        return notificationRepositorie.findAll();
    }
}
