package idlmaalem.ahmed.billingservice.repositories;

import idlmaalem.ahmed.billingservice.entities.Bill;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BillRepository extends JpaRepository<Bill,Long> {
}
