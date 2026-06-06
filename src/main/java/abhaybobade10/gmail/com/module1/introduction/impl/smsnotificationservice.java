package abhaybobade10.gmail.com.module1.introduction.impl;

import abhaybobade10.gmail.com.module1.introduction.notificationservice;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Conditional;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;


@Component
@Qualifier("smsnotify")
@ConditionalOnProperty(name ="notification.types",havingValue = "sms")
public class smsnotificationservice implements notificationservice{
    @Override
    public void send(String message){
        System.out.println("sms sending "+ message);
    }
}
