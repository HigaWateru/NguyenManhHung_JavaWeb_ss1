package org.example.model;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class SystemConfig {

    @Value("Cyber Gaming")
    private String name;

    @Value("08:00 AM")
    private String openHour;

    public void display() {
        System.out.println("Chi nhánh: " + name);
        System.out.println("Giờ mở cửa: " + openHour);
    }
}
