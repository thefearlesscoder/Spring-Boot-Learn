package org.example;

import org.example.notification.EmailService;

public class OrderService {
    EmailService notification = new EmailService();

    public void placeOrder(){
        System.out.println("Order place");
        notification.sendNotification();

        //tight coupling here, since the order sevice depend on the email service, if later other type of
        // notifiacation need to be sent then code change need to be done here. -> tight coupling
    }
}
