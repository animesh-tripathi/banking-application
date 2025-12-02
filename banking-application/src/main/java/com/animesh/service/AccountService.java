package com.animesh.service;

import com.animesh.dto.AccountDto;
import com.animesh.dto.TransactionDto;
import com.animesh.dto.TransferFundDto;
import com.animesh.entity.Transaction;

import java.util.List;

public interface AccountService {
    AccountDto createAccount(AccountDto accountDto);
    AccountDto getAccountById(Long id);
    AccountDto depositAmount(Long id , double amount);
    AccountDto withdrawAmount(Long id , double amount);
    List<AccountDto> getAllAccounts();
    void deleteAccount(Long id);
    void transferMoney(TransferFundDto transferFundDto);
    List<TransactionDto> getTransactionsByAccountId(Long id);
}
