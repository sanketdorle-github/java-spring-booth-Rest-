package com.sanket.ecomm_proj1.repository;

import com.sanket.ecomm_proj1.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaRepo extends JpaRepository<Product,Integer> {

}
