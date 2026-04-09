package com.codingshuttle.sakshi.module1.Implementation;

import com.codingshuttle.sakshi.module1.NotificationService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
//@Qualifier("smsNotify")
//@ConditionalOnProperty(name = "notification.type", havingValue = "sms")
public class SmSNotification implements NotificationService {
    @Override
    public void send(String message) {
        System.out.println("SMS Sending..."+message);
    }
}
