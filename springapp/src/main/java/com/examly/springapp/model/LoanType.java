package com.examly.springapp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class LoanType {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long loantypeId;
    @Column
    private String typeName;
  
    private String email;
    
    private String phone;
    
    private String address;
    public LoanType()
    {
        
    }
    public LoanType(Long laontypeId, String typeName, String email, String phone, String address) {
        this.loantypeId = laontypeId;
        this.typeName = typeName;
        this.email = email;
        this.phone = phone;
        this.address = address;
    }
    public Long getLoanTypeId() {
        return loantypeId;
    }
    public void setLoanTypeId(Long loantypeId) {
        this.loantypeId = loantypeId;
    }
    public String getTypeName() {
        return typeName;
    }
    public void settypeName(String typeName) {
        this.typeName =typeName;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getPhone() {
        return phone;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }
    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    
    
}
