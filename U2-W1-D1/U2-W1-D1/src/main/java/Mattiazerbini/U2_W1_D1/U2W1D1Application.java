package Mattiazerbini.U2_W1_D1;

import Mattiazerbini.U2_W1_D1.entities.Menu;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootApplication
public class U2W1D1Application {

	public static void main(String[] args) {
		var ctx = SpringApplication.run(U2W1D1Application.class, args);

		Menu menu = (Menu) ctx.getBean("menu");

		menu.printMenu();
	}

}
