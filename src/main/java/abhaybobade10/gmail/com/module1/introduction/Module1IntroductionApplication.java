package abhaybobade10.gmail.com.module1.introduction;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Module1IntroductionApplication implements CommandLineRunner {
	@Autowired
	final notificationservice notificationserviceobj;
		 public  Module1IntroductionApplication(notificationservice notificationserviceobj){
            this.notificationserviceobj = notificationserviceobj;
		 }
		 public static void main(String[]args){
			 SpringApplication.run(Module1IntroductionApplication.class,args);
	 }
	@Override
	public void run(String... args) throws Exception {
      notificationserviceobj.send("hello");
	}
}

