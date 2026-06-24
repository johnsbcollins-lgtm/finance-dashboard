package com.example.finance_backend;

import com.opencsv.CSVReader;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStreamReader;
import java.util.List;

@Service
public class ExpenseService {

    private final ExpenseRepository expenseRepository;

    public ExpenseService(ExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }

    public List<Expense> getExpenses() {
        return expenseRepository.findAll();
    }

    /*
    public boolean parseAndSaveCSV(MultipartFile file) throws Exception{

        this.barTracker();
        CSVReader csvReader = new CSVReader(new InputStreamReader(file.getInputStream()));

        String[] row;
        csvReader.readNext();

        //gotta add difference between spending and income later
        while(csvReader.readNext() != null){
            row = csvReader.readNext();
            double amount = Math.abs(Double.parseDouble(row[1]));

        }

    } */

    public Expense postExpense(String store, double amount) {
        Expense expense = new Expense(store, amount);
        return expenseRepository.save(expense);
    }

    //changed method because JPA
    public boolean deleteExpense(Long id) {
        if (expenseRepository.existsById(id)) {
            expenseRepository.deleteById(id);
            return true;
        }
        return false;
    }
}

