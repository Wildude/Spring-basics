package com.example.bsx.unit;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
//import static org.mockito.Mockito.mock;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

import java.math.BigDecimal;
import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.bsx.Exception.AccountNotFoundException;
import com.example.bsx.model.Account;
import com.example.bsx.repository.AccountRepository;
import com.example.bsx.service.TransferService;

@ExtendWith(MockitoExtension.class)
public class TransferServiceUnitTests {

    // creates a mock object
    @Mock
    private AccountRepository accountRepository;

    // injects the mock object
    @InjectMocks
    private TransferService transferService;

    @Test
    @DisplayName
    (
        "Test the amount is transferred " +
        "from one account to another " +
        "if no exception occurs."
    )
    public void moneyTransferHappyFlow() {
        //
        // 1. Assumption step
        //
        // defined input (sender)
        Account sender = new Account();
        sender.setId(1);
        sender.setAmount(new BigDecimal(1000));
        // defined input (receiver)
        Account destination = new Account();
        destination.setId(2);
        destination.setAmount(new BigDecimal(1000));
        // controlled mock behavior to return sender account
        given(
            accountRepository.findById(sender.getId())
        ) 
        .willReturn(Optional.of(sender));
        // controlled mock behavior to return receiver account
        given(
            accountRepository.findById(destination.getId())
        )
        .willReturn(Optional.of(destination));
        //
        // 2. Execution step
        // now we defined input (amount = 100)
        transferService.transferMoney(
            sender.getId(),
            destination.getId(),
            new BigDecimal(100)
        );
        //
        // 3. Validation
        // 
        // validate sender account
        verify(accountRepository)
        .changeAmount(1, new BigDecimal(900));
        // validate receiver account
        verify(accountRepository)
        .changeAmount(2, new BigDecimal(1100));
        // 
        // test ended
    }
    @Test
    @DisplayName
    (
        "Test what happens when " +
        "the receiver account is not found"
    )
    public void moneyTransferDestinationAccountNotFoundFlow() {
        //
        // 1. Assumption
        // only define sender input
        Account sender = new Account();
        sender.setId(1);
        sender.setAmount(new BigDecimal(1000));
        // control mock to return sender
        given(accountRepository.findById(1L))
        .willReturn(Optional.of(sender));
        // control mock to return receiver (as empty)
        given(accountRepository.findById(2L))
        .willReturn(Optional.empty());
        //
        // 2. Execution/Validation
        //
        assertThrows(
            AccountNotFoundException.class,
            () ->
            transferService
            .transferMoney(1L, 2L, new BigDecimal(100))
        );
        //
        // 3. Validation
        verify(accountRepository, never())
        .changeAmount(anyLong(), any());
        //
        // test ended
    }
}
