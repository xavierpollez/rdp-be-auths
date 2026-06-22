package it.rdpro.auths;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AuthsApplication {

	public static void main(String[] args) {
		/*SpringApplication app = new SpringApplication(AuthsApplication.class);
		app.addListeners(new EnvironmentDumpListener());
		app.run(args);*/
		SpringApplication.run(AuthsApplication.class, args);
	}

}
