package com.ultrastore.Payandinventory.Repository;

import com.ultrastore.Payandinventory.Model.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AddressRep extends JpaRepository<Address, Integer> {
}
