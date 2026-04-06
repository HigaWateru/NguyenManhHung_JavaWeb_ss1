package org.example;

public class NormalNoti implements Notification{
    @Override
    public void sendNotification(String username, double balance) {
        System.out.println("Sound: ");
    }
}
