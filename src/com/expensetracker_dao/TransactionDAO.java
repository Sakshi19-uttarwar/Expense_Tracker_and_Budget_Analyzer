package com.expensetracker_dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.expensetracker_model.Transaction;
import com.expensetracker_util.DBUtil;

public class TransactionDAO {

    public void addTransaction(Transaction t) {

        // STEP 1: create connection variable
        Connection con = DBUtil.getConnection();

        // STEP 2: check if connection is null
        if (con == null) {
            System.out.println("Database connection failed!");
            return;
        }

        // STEP 3: SQL query
        String sql =
                "INSERT INTO transactions (title, amount, type) VALUES (?, ?, ?)";

        try {
            // STEP 4: NOW con is known
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, t.getCategory());
            ps.setDouble(2, t.getAmount());
            ps.setString(3, t.getType());

            ps.executeUpdate();
            System.out.println("Transaction added successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
