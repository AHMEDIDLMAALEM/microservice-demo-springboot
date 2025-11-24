package idlmaalem.ahmed.billingservice.repositories;

import idlmaalem.ahmed.billingservice.entities.ProductItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductItemRepository extends JpaRepository<ProductItem,Long> {
}
