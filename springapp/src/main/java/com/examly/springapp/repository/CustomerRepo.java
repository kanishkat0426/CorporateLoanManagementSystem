package com.examly.springapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.examly.springapp.model.Customer;

@Repository
public interface CustomerRepo extends JpaRepository<Customer,Long> {
    Customer findByEmail(String email);
    @Query("select c from Customer c where c.email=?1")
    Customer getCustomerByEmail(String email);

    List<Customer> findByCreditScore(Double creditScore);
    @Query("select c from Customer c where c.creditScore=?1")
    List<Customer>getCustomersByCreditScore(Double creditScore);
}
