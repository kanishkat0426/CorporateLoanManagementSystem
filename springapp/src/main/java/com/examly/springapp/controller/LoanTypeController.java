package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.LoanType;

import com.examly.springapp.repository.LoanTypeRepo;

@RestController
@RequestMapping("/api/loantypes")
public class LoanTypeController{
    @Autowired
    private LoanTypeRepo loanTypeRepo;

    @PostMapping
    public ResponseEntity<LoanType>addLoanType(@RequestBody LoanType loanType){
        return ResponseEntity.status(201).body(loanTypeRepo.save(loanType));
    }

    @GetMapping()
    public List<LoanType>getAllLoanTypes(){
        return loanTypeRepo.findAll();
    }

    
    @PutMapping("/{id}")
    public ResponseEntity<LoanType>updateLoanType(@PathVariable Long id,@RequestBody LoanType updated){
        return loanTypeRepo.findById(id).map(l->{
            updated.setLoanTypeId(id);
            return ResponseEntity.ok(loanTypeRepo.save(updated));
        }).orElse(ResponseEntity.notFound().build());
    }

}