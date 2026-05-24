package com.sunny.notificationservice.consumer;

import com.sunny.notificationservice.event.UserCreatedEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationConsumer {

	//this we can think like @postmapping annotation. 
    @KafkaListener(
            topics = "user-created",
            groupId = "notification-group"
    )
    public void consume(UserCreatedEvent event) {

        System.out.println("Message Received");

        System.out.println(event);
    }
}