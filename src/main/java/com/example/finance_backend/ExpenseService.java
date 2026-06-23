package com.example.finance_backend;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

// Does Get, Post, and Delete Requests
@Service
public class ExpenseService {

    //using list as data storage until SQL database is set up
    private final List<Expense> expenses = new ArrayList<>();
    private final AtomicLong counter = new AtomicLong();

    //GET
    public List<Expense> getExpenses(){return expenses;}

    //POST
    public Expense postExpense(String store, double amount){
        Expense expense = new Expense(counter.incrementAndGet(), store, amount);
        expenses.add(expense);
        return expense;
    }

    //Reminder to myself--lambda expression. resulting function is like a one line for loop
    public boolean deleteExpense(Long id){
        return expenses.removeIf(expense -> expense.id().equals(id));
    }
}
