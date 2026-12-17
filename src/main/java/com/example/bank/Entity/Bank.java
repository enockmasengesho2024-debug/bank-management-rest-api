package com.example.bank.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.persistence.OneToMany;
import java.util.ArrayList;
import java.util.List;

@Entity

public class Bank{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;

    @OneToMany(mappedBy = "bank")
    @JsonIgnore
    private List<Account> accounts = new ArrayList<>();



   public Bank() {

   }

   public List<Account> getAccounts() {
       return accounts;
   }
   public Long getId() {
       return id;
   }

    public String getName() {
        return name;
    }
    public String getEmail() {
       return email;
    }

   public void setId(Long id) {
       this.id = id;
   }

   public void setName(String name) {
       this.name = name;
   }
   public void setEmail(String email) {
       this.email = email;
   }
}

