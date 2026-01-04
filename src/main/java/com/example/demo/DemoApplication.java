package com.example.demo;

import com.example.demo.models.Customer;
import com.example.demo.service.CustomerService;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

import java.util.Arrays;




@OpenAPIDefinition(info = @Info(title = "SpringBootAPiDocs", version = "1.0.0", description = "Api Documentation", contact = @Contact(name = "ayoub smayen", url = "#")))
@SpringBootApplication
@EnableScheduling
public class DemoApplication  implements CommandLineRunner {


	@Autowired
	private CustomerService customerService;
	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		customerService.saveAllCustomer(Arrays.asList(
						Customer.builder()
								.fullName("Customer 1")
								.emailAddress("customer1@gmail.com")
								.address("Customer Address One")
								.age(30)
								.build(),
						Customer.builder()
								.fullName("Customer 2")
								.emailAddress("customer2@gmail.com")
								.address("Customer Address Two")
								.age(28)
								.build(),
						Customer.builder()
								.fullName("Customer 3")
								.emailAddress("customer3@gmail.com")
								.address("Customer Address Three")
								.age(32)
								.build()
				)
		);
	}
}
