package com.animesh.dto;

public record TransferFundDto(Long senderId,
                              Long recieverId,
                              double amount) {
}
