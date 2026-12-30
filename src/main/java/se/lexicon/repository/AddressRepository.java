package se.lexicon.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se.lexicon.entity.Address;

public interface AddressRepository extends JpaRepository<Address, Long> {
}

