package com.indivaragroup.spring_challenge;

import com.indivaragroup.spring_challenge.configuration.AppConfig;
import com.indivaragroup.spring_challenge.connections.DatabaseConnection;
import com.indivaragroup.spring_challenge.interfacing.Animal;
import com.indivaragroup.spring_challenge.runner.BookRunner;
import com.indivaragroup.spring_challenge.runner.CalculatorRunner;
import com.indivaragroup.spring_challenge.runner.StudentRunner;
import com.indivaragroup.spring_challenge.service.*;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import javax.xml.crypto.Data;

@SpringBootApplication
public class SpringChallengeApplication {

	public static void main(String[] args) {

		ApplicationContext context = SpringApplication.run(SpringChallengeApplication.class, args);

		challenge1(context);
		challenge2(context);
		challenge3(context);
		challenge4(context);
		challenge5(context);
		challenge6(context);
		challenge7();
		challenge8(context);
		miniLibrary(context);

	}

	public static void challenge1(ApplicationContext context) {
		GreetingService greetingService = context.getBean(GreetingService.class);
		System.out.println(greetingService.sayHello());
	}

	public static void challenge2(ApplicationContext context) {
		GreetingService greetingService = context.getBean(GreetingService.class);
		greetingService.greet();
	}

	public static void challenge3(ApplicationContext context) {

		AnimalService animal = context.getBean(AnimalService.class);
		System.out.println(animal.getSound());

//		1. Apa yang terjadi saat aplikasi dijalankan?
//		2. Mengapa terjadi error?
// 		Error terjadi karena Cat dan Dog adalah @Component sehingga spring tidak mengetahui
//		harus menjalankan @Bean yang mana.

//		3. Bagaimana Cara memperbaikinya?
//		Memberi @Primary kepada Cat sehingga spring mengetahui mana yang harus dijalankan
//		Memberi @Qualifier kepada Dog sehingga spring menjalankannya terlebih dahulu

	}

	public static void challenge4(ApplicationContext context) {
		UserSession session1 = context.getBean(UserSession.class);
		UserSession session2 = context.getBean(UserSession.class);
		System.out.println(session1 == session2);

		/*
		@Scope("prototype")
		Hasilnya false karena session2 adalah proses baru

		@Scope("singleton")
		Hasilnya true karena session1 disimpan oleh spring, membuat new proses hanya pada saat pertama kali
		program dibuat
		*/
	}

	public static void challenge5(ApplicationContext context) {
		AppConfig appConfig = context.getBean(AppConfig.class);

		System.out.println(appConfig.applicationName());
	}

	public static void challenge6(ApplicationContext context) {
		CalculatorRunner calculatorRunner = context.getBean(CalculatorRunner.class);
		calculatorRunner.run();

	}

	public static void challenge7() {
		var contextDatabase = new AnnotationConfigApplicationContext(DatabaseConnection.class);
		DatabaseConnection databaseConnection = contextDatabase.getBean(DatabaseConnection.class);

		contextDatabase.close();

	}

	public static void challenge8(ApplicationContext context) {
		StudentRunner studentRunner = context.getBean(StudentRunner.class);
		studentRunner.run();
	}

	public static void miniLibrary(ApplicationContext context) {
		BookRunner bookRunner = context.getBean(BookRunner.class);
		bookRunner.run();
	}
}
