package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Customer;
import com.examly.springapp.model.Loan;
import com.examly.springapp.repository.CustomerRepo;

@Service
public class CustomerService {
    @Autowired
    private CustomerRepo customerRepo;

    public Customer addCustomer(Customer customer){
        return customerRepo.save(customer);
    }

    public List<Customer>getAllCustomers(){
        return customerRepo.findAll();
    }

    public Customer getCustomerById(Long id){
        return customerRepo.findById(id).orElse(null);
    }

    public Customer updateCustomer(Long id,Customer updated){
        Customer existing=customerRepo.findById(id).orElse(null);
        if(existing != null){
            existing.setCustomerName(updated.getCustomerName());
            existing.setEmail(updated.getEmail());
            existing.setPhoneNumber(updated.getPhoneNumber());
            existing.setAddress(updated.getAddress());
            existing.setCreditScore(updated.getCreditScore());
            return customerRepo.save(existing);
        }
        return null;
    }
    
    public void deleteCustomer(Long id){
        customerRepo.deleteById(id);
    }

    public Customer getCustomerByEmail(String email){
        return customerRepo.findByEmail(email);
    }

    public List<Customer> getCustomersByCreditScore(Double score){
        return customerRepo.findByCreditScore(score);
    }

}
