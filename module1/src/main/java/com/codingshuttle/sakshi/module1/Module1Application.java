package com.codingshuttle.sakshi.module1;

import com.codingshuttle.sakshi.module1.Implementation.EmailNotification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
public class Module1Application implements CommandLineRunner {
//    @Autowired
//    final NotificationService notificationServiceObj;//Field Dependency Injection
//
//    public Module1Application(/*@Qualifier("emailNotify")*/ NotificationService notificationServiceObj) {
//        this.notificationServiceObj = notificationServiceObj;//Constructor Dependency Injection
//    }
    @Autowired
    Map<String, NotificationService> notificationServiceMap = new HashMap<>();
    public static void main(String[] args) {
        SpringApplication.run(Module1Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
//        notificationServiceObj.send("Good Job Sakshi!!");
        for (var notificationService: notificationServiceMap.entrySet()){
            System.out.println(notificationService.getKey());
            notificationService.getValue().send("Good Job Sakshi!!");
        }
    }


    //PaymentService
    /*    @Autowired
    PaymentService paymentServiceObj;
    public static void main(String[] args) {
        SpringApplication.run(Module1Application.class, args);
	} */

/*    @Override
    public void run(String... args) throws Exception {
        paymentServiceObj.pay();
    } */
}
