package com.example.bsx.repository;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jdbc.repository.query.Modifying;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;

import com.example.bsx.model.Account;

public interface AccountRepository 
extends CrudRepository<Account, Long> {
    // finds account by Id
    // auto-implemented by Spring Data as
    // `findById`
    //public Account findAccountById(long id);
    @Query
    ("SELECT * FROM account WHERE name = :name")
    List<Account> 
    findAccountsByName(String name);

    // changes amount of an account by id
    @Modifying
    @Query
    ("UPDATE account SET amount = :amount WHERE id = :id")
    public void changeAmount(long id, 
    BigDecimal amount);
    // gets all account details:
    // auto-implmeneted by Spring Data now
    // as findAll() is inherited from CrudRepository
    // public List<Account> findAllAccounts();
}
