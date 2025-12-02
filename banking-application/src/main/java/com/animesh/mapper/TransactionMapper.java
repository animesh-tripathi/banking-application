package com.animesh.mapper;

import com.animesh.dto.AccountDto;
import com.animesh.dto.TransactionDto;
import com.animesh.entity.Account;
import com.animesh.entity.Transaction;

public class TransactionMapper {
    public static TransactionDto transactionToTransactionDto(Transaction transaction){
        TransactionDto transactionDto = new TransactionDto(transaction.getId(),transaction.getAccountId(),transaction.getAmount(),
                transaction.getTransactionType(),transaction.getTimestamp());
        return transactionDto;
    }
}
