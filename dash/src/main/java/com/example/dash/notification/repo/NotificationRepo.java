package com.example.dash.notification.repo;

import com.example.dash.notification.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepo  extends JpaRepository<Notification,Long> {

}
