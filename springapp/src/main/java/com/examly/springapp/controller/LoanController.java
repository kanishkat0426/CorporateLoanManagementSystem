package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Loan;
import com.examly.springapp.repository.LoanRepo;
import com.examly.springapp.service.LoanService;


@RestController
@RequestMapping("/api/loans")
public class LoanController{
    @Autowired
    private LoanRepo loanRepo;

    @Autowired
    private LoanService loanService;

    @PostMapping
    public ResponseEntity<Loan>addLoan(@RequestBody Loan loan){
        return ResponseEntity.status(201).body(loanRepo.save(loan));
    }

    @GetMapping()
    public List<Loan>getAllLoans(){
        return loanRepo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Loan>getLoanById(@PathVariable Long id){
        return loanRepo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Loan>updateCustomer(@PathVariable Long id,@RequestBody Loan updated){
        return loanRepo.findById(id).map(l->{
            updated.setLoanId(id);
            return ResponseEntity.ok(loanRepo.save(updated));
        }).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<?>getLoansByStatus(@PathVariable String status){
        List<Loan>loans=loanService.getLoansByStatus(status);
        if(loans.isEmpty())
        {
            return new ResponseEntity<>("No loans found with status: REJECTED",HttpStatus.NO_CONTENT);
        }
    return new ResponseEntity<>(loans,HttpStatus.OK);
    }
}