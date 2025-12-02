package com.animesh.mapper;

import com.animesh.dto.AccountDto;
import com.animesh.entity.Account;

public class AccountMapper {

    public static Account accountDtoToAccount(AccountDto accountDto){
        Account account = new Account();
        account.setAccountHolderName(accountDto.accountHolderName());
        account.setBalance(accountDto.balance());
        return account;
    }

    public static AccountDto accountToAccountDto(Account account){
        AccountDto accountDto=new AccountDto(account.getId(),account.getAccountHolderName(),account.getBalance());
        return accountDto;
    }
}
