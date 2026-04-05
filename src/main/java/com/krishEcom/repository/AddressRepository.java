package com.krishEcom.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.krishEcom.model.Address;

public interface AddressRepository extends JpaRepository<Address, Long> {

}
