import React from "react";

function TransactionList({ expenses }) {
  return (
    <div style={{ marginBottom: "20px" }}>
      <h3>Expenses:</h3>
      {expenses.length === 0 ? (
        <p>No expenses yet.</p>
      ) : (
        expenses.map((exp, index) => (
          <p key={index}>
            {exp.name}: ₹{exp.amount}
          </p>
        ))
      )}
    </div>
  );
}

export default TransactionList;
