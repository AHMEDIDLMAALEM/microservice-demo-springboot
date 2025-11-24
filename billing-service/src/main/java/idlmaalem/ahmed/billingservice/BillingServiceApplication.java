package idlmaalem.ahmed.billingservice;

import idlmaalem.ahmed.billingservice.entities.Bill;
import idlmaalem.ahmed.billingservice.entities.ProductItem;
import idlmaalem.ahmed.billingservice.feign.CustomerRestClient;
import idlmaalem.ahmed.billingservice.feign.ProductRestClient;
import idlmaalem.ahmed.billingservice.models.Customer;
import idlmaalem.ahmed.billingservice.models.Product;
import idlmaalem.ahmed.billingservice.repositories.BillRepository;
import idlmaalem.ahmed.billingservice.repositories.ProductItemRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import java.util.Collection;
import java.util.Date;
import java.util.Random;

@SpringBootApplication
@EnableFeignClients
public class BillingServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(BillingServiceApplication.class, args);
    }


    @Bean
    CommandLineRunner commandLineRunner(BillRepository billRepository,
                                        ProductItemRepository productItemRepository,
                                        CustomerRestClient customerRestClient,
                                        ProductRestClient productRestClient){
        return args -> {
          Collection<Customer> customers = customerRestClient.getCustomers().getContent();
          Collection<Product> products = productRestClient.getProducts().getContent();


            customers.forEach(customer -> {
               Bill bill = Bill.builder()
                       .billingDate(new Date())
                       .customerId(customer.getId())
                       .build();
               billRepository.save(bill);

               products.forEach(product->{
                   ProductItem item = ProductItem.builder()
                           .bill(bill)
                           .productId(product.getId())
                           .quantity(1+new Random().nextInt(10))
                           .unitPrice(product.getPrice())
                           .build();
                   productItemRepository.save(item);
               });
            });
        };

    }
}
