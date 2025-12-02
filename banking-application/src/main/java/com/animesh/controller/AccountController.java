package com.animesh.controller;

import com.animesh.dto.AccountDto;
import com.animesh.dto.TransactionDto;
import com.animesh.dto.TransferFundDto;
import com.animesh.entity.Transaction;
import com.animesh.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("api/accounts")
public class AccountController {

    private AccountService accountService;

    @Autowired
    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping
    ResponseEntity<AccountDto> addAccount(@RequestBody AccountDto accountDto){
        AccountDto savedAccountDto=accountService.createAccount(accountDto);
        return new ResponseEntity<>(savedAccountDto, HttpStatus.CREATED);
    }

    @GetMapping("{id}")
    ResponseEntity<AccountDto> getAccount(@PathVariable Long id){
        return new ResponseEntity<>(accountService.getAccountById(id),HttpStatus.FOUND);
    }

    @PutMapping("{id}/deposit")
    ResponseEntity<AccountDto> depositAmount(@PathVariable Long id
            ,@RequestBody Map<String,Double> request){
        double amount = request.get("amount");
        AccountDto accountDto=accountService.depositAmount(id, amount);
        return ResponseEntity.ok(accountDto);
    }

    @PutMapping("{id}/withdraw")
    ResponseEntity<AccountDto> withdraw(@PathVariable Long id,
                                        @RequestBody Map<String,Double> request){
        double amount = request.get("amount");
        AccountDto accountDto = accountService.withdrawAmount(id,amount);
        return new ResponseEntity<>(accountDto,HttpStatus.OK);
    }

    @GetMapping
    ResponseEntity<List<AccountDto>> getAllAccounts(){
        List<AccountDto> accounts = accountService.getAllAccounts();
        return ResponseEntity.ok(accounts);
    }

    @DeleteMapping("{id}")
    ResponseEntity<String> deleteAccount(@PathVariable Long id){
        accountService.deleteAccount(id);
        return ResponseEntity.ok("Accounr deleted successfully");
    }

    @PutMapping("transfer")
    ResponseEntity<String> transferMoney(@RequestBody TransferFundDto transferFundDto){
        accountService.transferMoney(transferFundDto);
        return new ResponseEntity<>("Transaction successfull",HttpStatus.OK);
    }

    @GetMapping("{id}/transactions")
    ResponseEntity<List<TransactionDto>> getTransactionsByAccountId(@PathVariable Long id){
        List<TransactionDto> transactions=accountService.getTransactionsByAccountId(id);
        return ResponseEntity.ok(transactions);
    }

}
