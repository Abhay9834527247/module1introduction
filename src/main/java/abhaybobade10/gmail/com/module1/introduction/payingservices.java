package abhaybobade10.gmail.com.module1.introduction;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;
//@Component
public class payingservices {
    public void pay (){
        System.out.println("paying");
    }
  //  @PostConstruct
    public void beforepaying (){
        System.out.println("before paying");
    }
   // @PreDestroy
    public void afterpaying (){
        System.out.println("afterpaying");
    }
}
