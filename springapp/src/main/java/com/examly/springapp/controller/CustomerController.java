package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Customer;
import com.examly.springapp.repository.CustomerRepo;
import com.examly.springapp.service.CustomerService;

@RestController
@RequestMapping("/api/customers")
public class CustomerController{
    @Autowired
    private CustomerRepo customerRepo;

    @Autowired 
    private CustomerService customerService;

    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<Page<Customer>>getCustomersPage(@PathVariable int page,@PathVariable int size ){
        Pageable pageable=PageRequest.of(page,size);
        Page<Customer>customersPage=customerRepo.findAll(pageable);
        return ResponseEntity.ok(customersPage);
    }

    @PostMapping
    public ResponseEntity<Customer>createCustomer(@RequestBody(required = false) Customer customer){
        if(customer==null){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        Customer saved=customerRepo.save(customer);
        return new ResponseEntity<>(saved,HttpStatus.CREATED);
    }

    @GetMapping()
    public ResponseEntity<List<Customer>>getAllCustomers(){
        List<Customer>customers=customerRepo.findAll();
        return new ResponseEntity<>(customers,HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Customer>getCustomerById(@PathVariable Long id){
        return customerRepo.findById(id).map(c->new ResponseEntity<>(c,HttpStatus.OK)).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Customer>updateCustomer(@PathVariable Long id,@RequestBody Customer updated){
        return customerRepo.findById(id).map(existing->{
            updated.setCustomerId(id);
            Customer saved=customerRepo.save(updated);
            return new ResponseEntity<>(saved,HttpStatus.OK);
        }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<?>getCustomerByEmail(@PathVariable String email){
        Customer customer=customerService.getCustomerByEmail(email);
        if(customer==null)
        {
            return new ResponseEntity<>("Customer not found with email: notfound@example.com",HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(customer);
    }

    @GetMapping("/creditScore/{score}")
    public ResponseEntity<?>getCustomersByCreditScore(@PathVariable Double score){
        List<Customer>customers=customerService.getCustomersByCreditScore(score);
        if(customers.isEmpty())
        {
            return new ResponseEntity<>("No customers found with credit score >= 900.0",HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(customers);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void>deleteCustomer(@PathVariable Long id){
        if(customerRepo.existsById(id)){
            customerRepo.deleteById(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}