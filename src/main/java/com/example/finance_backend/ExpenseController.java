package com.example.finance_backend;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

//holds and manages data
@CrossOrigin(origins = "http://localhost:3000")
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
        return expenseService.postExpense(expense.getStore(), expense.getAmount());
    }
    /*
    @PostMapping("/upload")
    public ResponseEntity<String> uploadCSV(@RequestParam("file") MultipartFile file){try {
        expenseService.parseAndSaveCSV(file);
        return ResponseEntity.ok("CSV uploaded successfully");
    } catch (Exception e) {
        return ResponseEntity.status(500).body("Upload failed: " + e.getMessage());
    }
    } */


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
