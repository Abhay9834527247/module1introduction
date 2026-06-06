package abhaybobade10.gmail.com.module1.introduction.impl;

import abhaybobade10.gmail.com.module1.introduction.notificationservice;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;


@Component
@Qualifier("emailnotify")
@ConditionalOnProperty(name ="notification.types",havingValue = "email")
public class emailnotificationservice implements notificationservice {
    @Override
    public void send(String message) {
        System.out.println("email sending " + message );
    }
}
