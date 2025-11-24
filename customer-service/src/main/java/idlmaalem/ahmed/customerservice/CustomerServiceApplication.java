package idlmaalem.ahmed.customerservice;

import idlmaalem.ahmed.customerservice.config.CustomerConfigParams;
import idlmaalem.ahmed.customerservice.entities.Customer;
import idlmaalem.ahmed.customerservice.repositories.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableConfigurationProperties(CustomerConfigParams.class)
public class CustomerServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CustomerServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(CustomerRepository customerRepository){
        return args -> {
            customerRepository.save(Customer.builder().name("Ahmed").adress("Tamanar").password("123").build());
            customerRepository.save(Customer.builder().name("Abdellah").adress("Agadir").password("123").build());
            customerRepository.save(Customer.builder().name("Hicham").adress("Ait Melloul").password("123").build());
        };
    }

}
