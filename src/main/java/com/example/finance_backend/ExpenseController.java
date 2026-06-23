package com.example.finance_backend;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

//holds and manages data

@RestController
@RequestMapping("/expenses")
public class ExpenseController {

    //final cause we don't want variable name to be reassigned
    private final ExpenseService expenseService;

    //Spring Boot dependecy injection--still not 100% on what the benefits of this are
    public ExpenseController(ExpenseService expenseService){
        this.expenseService = expenseService;
    }

    //Get all expenses
    @GetMapping
    public List<Expense> getExpenses(){
        return expenseService.getExpenses();
    }

    //New expense
    //RequestBody is pretty awesome automatically creates expense object from JSON
    @PostMapping
    public Expense postExpense(@RequestBody Expense expense){
        return expenseService.postExpense(expense.store(), expense.amount());
    }

    //Delete
    //returns 200 status code and "Expense Deleted" if successful
    //404 if not
    //using status codes instead of strings makes response easier--don't have to parse
    //response strings in the frontend
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteExpense(@PathVariable Long id){
        boolean deleted = expenseService.deleteExpense(id);
        if(deleted)
            return ResponseEntity.ok("Expense Deleted");
        else{
            return ResponseEntity.notFound().build();
        }
    }
}
