package org.example;

import org.example.notification.NotificationService;

public class OrderService {

    NotificationService notification;
    public OrderService(NotificationService notification){
        this.notification = notification;
    }

    public void setNotification(NotificationService notification) {
        this.notification = notification;
    }

    public OrderService(){

    }

    public void placeOrder(){
        System.out.println("Order place");
        notification.sendNotification();

        //tight coupling here, since the order sevice depend on the email service, if later other type of
        // notifiacation need to be sent then code change need to be done here. -> tight coupling


        // after interface decoupling but still the object is created inside the order service
        // but the object related to the notification should not be creatd here
        // Simgle reposibiity failing here
        // open and close priciple alos failing
        // factory design hsould be used for creating the notificationn.

    }
}
