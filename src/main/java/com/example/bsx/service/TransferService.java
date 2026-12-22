package com.example.bsx.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.bsx.Exception.AccountNotFoundException;
import com.example.bsx.model.Account;
import com.example.bsx.repository.AccountRepository;

@Service
public class TransferService {
    // auto-wire
    private final AccountRepository accountRepository;
    public TransferService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }
    @Transactional
    public void transferMoney(
        long idSender, long idReceiver,
        BigDecimal amount
    ) {
        Account sender =
        accountRepository.findById(idSender)
        .orElseThrow(() -> new AccountNotFoundException());
        Account receiver =
        accountRepository.findById(idReceiver)
        .orElseThrow(() -> new AccountNotFoundException());
        BigDecimal senderNewAmount =
        sender.getAmount().subtract(amount);
        BigDecimal receiverNewAmount =
        receiver.getAmount().add(amount);
        accountRepository
        .changeAmount(idSender, senderNewAmount);
        accountRepository
        .changeAmount(idReceiver, receiverNewAmount);
    }
    // find accounts by Name:
    public List<Account> 
    findAccountsbyName(String name) {
        return accountRepository
        .findAccountsByName(name);
    }
    // get all accounts info:
    public Iterable<Account> getAllAccounts() {
        return accountRepository.
        findAll();
    }
    
}
