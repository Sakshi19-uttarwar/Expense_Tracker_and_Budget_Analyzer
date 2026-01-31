package com.expensetracker_service;

import com.expensetracker_dao.TransactionDAO;
import com.expensetracker_model.Transaction;

public class TransactionService {

    private TransactionDAO dao = new TransactionDAO();

    public void addTransaction(Transaction transaction) {
        dao.addTransaction(transaction);
    }
}
