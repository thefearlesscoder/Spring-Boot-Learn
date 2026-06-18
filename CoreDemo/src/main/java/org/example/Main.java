package org.example;

import org.example.notification.EmailService;
import org.example.notification.NotificationService;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        NotificationService notification = new EmailService(); // dependency injection.
        //OrderService order = new OrderService(notification);
        //order.placeOrder();

        OrderService order = new OrderService();
        order.setNotification(notification);
        order.placeOrder();
    }
}

// a class should ask way it needs and not build everything itself
// spring automates the dependency injection
