package com.example.finance_backend;

//Data type basically
//Using record simplifies the constructor and automatically creates accessor methods
//basically immutable, which is fine for its purpose
public record Expense(Long id, String store, double amount){}
//id--unqiue purchase indentifier
//store--i.e blarnes/sals
