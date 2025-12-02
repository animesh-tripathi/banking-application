package com.animesh.service;

import com.animesh.dto.AccountDto;
import com.animesh.dto.TransactionDto;
import com.animesh.dto.TransferFundDto;
import com.animesh.entity.Account;
import com.animesh.entity.Transaction;
import com.animesh.enums.TransactionType;
import com.animesh.exception.AccountNotExistsException;
import com.animesh.exception.InsufficientBalanceException;
import com.animesh.mapper.AccountMapper;
import com.animesh.mapper.TransactionMapper;
import com.animesh.repository.AccountRepository;
import com.animesh.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AccountServiceImpl implements AccountService{
    private AccountRepository accountRepository;
    private TransactionRepository transactionRepository;

    @Autowired
    public AccountServiceImpl(AccountRepository accountRepository,TransactionRepository transactionRepository) {

        this.accountRepository = accountRepository;
        this.transactionRepository= transactionRepository;
    }

    @Override
    public AccountDto createAccount(AccountDto accountDto) {
        Account account = AccountMapper.accountDtoToAccount(accountDto);
        Account savedAccount=accountRepository.save(account);
        return AccountMapper.accountToAccountDto(savedAccount);
    }

    @Override
    public AccountDto getAccountById(Long id) {
        Account account = accountRepository.findById(id)
                .orElseThrow(()-> new AccountNotExistsException("Account with id "+id+" not exists"));
        return AccountMapper.accountToAccountDto(account);
    }

    @Override
    public AccountDto depositAmount(Long id, double amount) {
        Account account = accountRepository.findById(id)
                .orElseThrow(()->new AccountNotExistsException("Account not exists with id "+id));
        account.setBalance(account.getBalance()+amount);
        Account savedAccount = accountRepository.save(account);

        Transaction transaction=new Transaction();
        transaction.setAccountId(id);
        transaction.setAmount(amount);
        transaction.setTimestamp(LocalDateTime.now());
        transaction.setTransactionType(TransactionType.DEPOSIT);
        transactionRepository.save(transaction);
        return AccountMapper.accountToAccountDto(savedAccount);
    }

    @Override
    public AccountDto withdrawAmount(Long id, double amount) {
        Account account = accountRepository.findById(id)
                .orElseThrow(()-> new AccountNotExistsException("Account does not exists with id "+id));
        if(!(account.getBalance()>=amount)){
            throw new InsufficientBalanceException("Not enough balance to withdraw "+ amount + "rupees");
        }
        account.setBalance(account.getBalance()-amount);
        Account savedAccount = accountRepository.save(account);

        Transaction transaction=new Transaction();
        transaction.setAccountId(id);
        transaction.setAmount(amount);
        transaction.setTimestamp(LocalDateTime.now());
        transaction.setTransactionType(TransactionType.WITHDRAW);
        transactionRepository.save(transaction);

        return AccountMapper.accountToAccountDto(savedAccount);
    }

    @Override
    public List<AccountDto> getAllAccounts() {
        List<Account> accounts = accountRepository.findAll();
        List<AccountDto> accountDtos = accounts.stream()
                .map(e->AccountMapper.accountToAccountDto(e))
                .collect(Collectors.toList());
        return accountDtos;
    }

    @Override
    public void deleteAccount(Long id) {
        Account account = accountRepository.findById(id)
                .orElseThrow(()->new AccountNotExistsException("Account does not exists with id "+id));
        accountRepository.delete(account);
    }

    @Override
    public void transferMoney(TransferFundDto transferFundDto) {
        Long senderId = transferFundDto.senderId();
        Long recieverId= transferFundDto.recieverId();
        double amount= transferFundDto.amount();


        Account senderAccount = accountRepository.findById(senderId)
                .orElseThrow(()-> new AccountNotExistsException("Sender account with id "+senderId
                +" does not exists"));

        Account recieverAccount = accountRepository.findById(recieverId)
                .orElseThrow(()-> new AccountNotExistsException("Reciever account with id "+recieverId
                        +" does not exists"));
        if(senderAccount.getBalance()<amount){
            throw new InsufficientBalanceException("Sender does not have sufficient balance");
        }
        senderAccount.setBalance(senderAccount.getBalance()-amount);
        recieverAccount.setBalance(recieverAccount.getBalance()+amount);

        Transaction transaction=new Transaction();
        transaction.setAccountId(senderId);
        transaction.setAmount(amount);
        transaction.setTimestamp(LocalDateTime.now());
        transaction.setTransactionType(TransactionType.TRANSFER);
        transactionRepository.save(transaction);

        accountRepository.save(senderAccount);
        accountRepository.save(recieverAccount);
    }

    @Override
    public List<TransactionDto> getTransactionsByAccountId(Long id) {
        accountRepository.findById(id).orElseThrow(()->new AccountNotExistsException("Account does not exists with id "+id));
        List<Transaction> transactions=transactionRepository.findByAccountIdOrderByTimestampDesc(id);
        return transactions.stream().map(e-> TransactionMapper.transactionToTransactionDto(e)).collect(Collectors.toList());
    }
}
