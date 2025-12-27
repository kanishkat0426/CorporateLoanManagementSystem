package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Loan;
import com.examly.springapp.repository.LoanRepo;

@Service
public class LoanService {
    @Autowired
    private LoanRepo loanRepo;

    public List<Loan>getLoansByStatus(String status){
        return loanRepo.findByStatus(status);
    }

    public Loan addLoan(Loan loan){
        return loanRepo.save(loan);
    }

    public List<Loan>getAllLoans(){
        return loanRepo.findAll();
    }

    public Loan updateLoan(Long id,Loan updated){
        Loan existing = loanRepo.findById(id).orElse(null);
        if(existing!=null){
            existing.setLoanAmount(updated.getLoanAmount());
            existing.setInterestRate(updated.getInterestRate());
            existing.setTenureMonths(updated.getTenureMonths());
            existing.setStatus(updated.getStatus());
            return loanRepo.save(existing);
        }
        return null;
    }
}
