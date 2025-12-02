package com.animesh.dto;
//
//import lombok.Data;
//
//@Data
//public class AccountDto {
//    private Long id;
//    private String accountHolderName;
//    private double balance;
//}

/*
we get getters , private and final fields
overriden toString() , ALlARgsContructor , equals() and hashCode() method

getter method is of the form AccountDto.balance() unlike pojo AccountDto.getBalance()
ANd we do not have setter methods to we are not provided with no args constructor s,

we have to use all args constructor

refer AccountMapper Class for example
 */

public record AccountDto(Long id,String accountHolderName,double balance) {
}