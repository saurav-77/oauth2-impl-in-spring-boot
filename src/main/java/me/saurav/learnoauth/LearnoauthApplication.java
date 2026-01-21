package me.saurav.learnoauth;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LearnoauthApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(LearnoauthApplication.class, args);
		System.out.println("App is running...");
	}

	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
		
	}

}
