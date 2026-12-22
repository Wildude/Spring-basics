package com.example.bsx.repository;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.example.bsx.model.Account;
import com.example.bsx.model.AccountRowMapper;

@Repository
public class AccountRepository {
    // auto-wire
    private final JdbcTemplate jdbc;
    public AccountRepository (JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }
    // finds account by Id
    public Account findAccountById(long id) {
        String sql = 
        "SELECT * FROM account WHERE id = ?";

        return jdbc.queryForObject(sql, 
        new AccountRowMapper(), id);
    }
    // changes amount of an account by id
    public void changeAmount(long id, 
    BigDecimal amount) {
        String sql = 
        "UPDATE account SET amount = ? WHERE id = ?";

        jdbc.update(sql, amount, id);
    }

    // gets all account details:
    public List<Account> findAllAccounts() {
        String sql = "SELECT * FROM account";
        
        return jdbc.query(sql, 
        new AccountRowMapper());
    }

}
