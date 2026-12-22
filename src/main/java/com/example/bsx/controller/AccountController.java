package com.example.bsx.controller;

//import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.bsx.model.Account;
import com.example.bsx.model.TransferRequest;
import com.example.bsx.service.TransferService;

@RestController
public class AccountController {
    // autowire
    private TransferService transferService;
    public AccountController(TransferService transferService) {
        this.transferService = transferService;
    }
    // transferring money:
    @PostMapping ("/transfer")
    public void transferMoney(
        @RequestBody TransferRequest request
    ) {
        transferService.transferMoney(
            request.getSenderAccountId(),
            request.getReceiverAccountId(),
            request.getAmount()
        );
    }
    // get all accounts:
    @GetMapping ("/accounts")
    public Iterable<Account> getAllAccounts(
        @RequestParam (required = false) String name
    ) {
        if(name == null)
            return transferService.getAllAccounts();
        else 
            return transferService.findAccountsbyName(name);
    }
}
