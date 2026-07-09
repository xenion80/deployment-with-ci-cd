package com.demo.codingshuttle.springboot_deployement_with_ci.cd.week_8;

import com.demo.codingshuttle.springboot_deployement_with_ci.cd.week_8.services.DataService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
@RequiredArgsConstructor
@SpringBootApplication
public class Week8Application implements CommandLineRunner {

//	private final DataService dataService;
	@Value("${my.variable}")
	private String myvariable;

	public static void main(String[] args) {
		SpringApplication.run(Week8Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		System.out.println("my variable "+myvariable);
		System.out.println(System.getenv("DB_HOST_URL"));
//		System.out.println("The data is:"+dataService.getData());

	}
}
