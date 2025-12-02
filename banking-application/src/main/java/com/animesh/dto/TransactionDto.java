package com.animesh.dto;

import com.animesh.enums.TransactionType;

import java.time.LocalDateTime;

public record TransactionDto(Long id,
                             Long accountId,
                             double amount,
                             TransactionType transactionType,
                             LocalDateTime timestamp) {
}
