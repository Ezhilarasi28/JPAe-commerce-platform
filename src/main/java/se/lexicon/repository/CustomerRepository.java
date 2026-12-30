package se.lexicon.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se.lexicon.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
