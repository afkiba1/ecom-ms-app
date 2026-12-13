package orf.afiss.customerservice;

import orf.afiss.customerservice.entities.Customer;
import orf.afiss.customerservice.repository.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CustomerServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(CustomerServiceApplication.class, args);

	}

	@Bean
	CommandLineRunner start(CustomerRepository customerRepository){
		return  args -> {
			customerRepository.save(new Customer(null,"Mohamed","med@gmail.com"));
			customerRepository.save(Customer.builder()
					.name("Afiss").email("afiss@gmail.com").build());
			customerRepository.save(Customer.builder()
					.name("Yassine").email("yassine@gmail.com").build());

		};
	}

}
