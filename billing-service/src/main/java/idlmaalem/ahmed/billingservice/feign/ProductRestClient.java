package idlmaalem.ahmed.billingservice.feign;

import idlmaalem.ahmed.billingservice.models.Product;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.hateoas.PagedModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "inventory-service")
public interface ProductRestClient {
    @GetMapping("/api/products/{id}")
    Product getProduct(@PathVariable String id);


    @GetMapping("/api/products")
    PagedModel<Product> getProducts();
}
