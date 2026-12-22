package com.example.bsx.integration;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import com.example.bsx.MainWeb;
import com.example.bsx.model.Account;
import com.example.bsx.repository.AccountRepository;
import com.example.bsx.service.TransferService;

@SpringBootTest (classes = MainWeb.class)
public class TransferServiceSpringIntegrationTests {
    // mock object created as bean
    @MockitoBean
    private AccountRepository accountRepository;
    // tested object injected with mock bean
    @Autowired
    private TransferService transferService;

    @Test
    @DisplayName
    (
        "Test integration between " +
        "TransferService and Spring"
    )
    void transferServiceTransferAmountTest() {
        // 1. assumption
        //
        // sender input
        Account sender = new Account();
        sender.setId(1);
        sender.setAmount(new BigDecimal(1000));
        // receiver input
        Account receiver = new Account();
        receiver.setId(2);
        receiver.setAmount(new BigDecimal(1000));
        // mock findById() to return sender
        when(accountRepository.findById(1L))
        .thenReturn(Optional.of(sender));
        // mock findById() to return receiver
        when(accountRepository.findById(2L))
        .thenReturn(Optional.of(receiver));
        // 
        // 2. execution
        //
        transferService
        .transferMoney(1, 2, new BigDecimal(100));
        //
        // 3. validation
        //
        // check changeAmount() for sender id
        verify(accountRepository)
        .changeAmount(1, new BigDecimal(900));
        // check changeAmount() for receiver id
        verify(accountRepository)
        .changeAmount(2, new BigDecimal(1100));
        //
        // test ends
    }

}
