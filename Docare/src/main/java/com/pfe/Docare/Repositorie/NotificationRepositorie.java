package com.pfe.Docare.Repositorie;

import com.pfe.Docare.Entite.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificationRepositorie extends JpaRepository<Notification, Long> {
    List<Notification> findBySeenFalse();
}
