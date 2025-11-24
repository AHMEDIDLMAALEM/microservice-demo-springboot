package idlmaalem.ahmed.inventoryservice;

import idlmaalem.ahmed.inventoryservice.entities.Product;
import idlmaalem.ahmed.inventoryservice.repositories.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.UUID;

@SpringBootApplication
public class InventoryServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(InventoryServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(ProductRepository productRepository){
        return args -> {
          productRepository.save(Product.builder().id(UUID.randomUUID().toString()).name("Hat").price(20000).quantity(145).build());
          productRepository.save(Product.builder().id(UUID.randomUUID().toString()).name("Gloves").price(200).quantity(456).build());
          productRepository.save(Product.builder().id(UUID.randomUUID().toString()).name("CAr").price(2000000).quantity(4).build());
          productRepository.save(Product.builder().id(UUID.randomUUID().toString()).name("House").price(20000000).quantity(2).build());
        };
    }

}
