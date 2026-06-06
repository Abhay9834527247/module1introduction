package abhaybobade10.gmail.com.module1.introduction;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class appconfg {

    @Bean
    public payingservices payingservicesobj() {
       return new payingservices();
    }
}