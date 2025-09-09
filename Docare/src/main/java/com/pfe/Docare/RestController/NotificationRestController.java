package com.pfe.Docare.RestController;

import com.pfe.Docare.Entite.Notification;
import com.pfe.Docare.Service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/notification")
@CrossOrigin("*")


public class NotificationRestController {

    @Autowired
    NotificationService notificationService;

    // ⚡ Toutes les notifications (utilisé dans loadNotifications())
    @GetMapping
    public ResponseEntity<List<Notification>> getAllNotifications() {
        return ResponseEntity.ok(notificationService.getAllNotifications());
    }

    //  Marquer tout comme lu (optionnel mais utile)
    @PutMapping("/markAllAsRead")
    public ResponseEntity<?> markAllAsRead() {
        List<Notification> unseen = notificationService.getUnseenNotifications();
        for (Notification notif : unseen) {
            notif.setSeen(true);
            notificationService.markAsSeen(notif.getId()); // ou bien tout mettre à jour en bloc
        }
        return ResponseEntity.ok("Toutes les notifications ont été marquées comme lues.");
    }

    //  Marquer une seule notification comme lue
    @PutMapping("/{id}/seen")
    public ResponseEntity<?> markAsSeen(@PathVariable Long id) {
        notificationService.markAsSeen(id);
        return ResponseEntity.ok("Notification marquée comme lue.");
    }
}
