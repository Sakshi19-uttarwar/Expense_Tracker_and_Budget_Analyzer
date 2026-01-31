import React from "react";

function SummaryCard({ budget, totalExpenses }) {
  const remaining = budget - totalExpenses;
  const progress = budget > 0 ? (totalExpenses / budget) * 100 : 0;

  return (
    <div style={{ marginBottom: "20px" }}>
      <p>Monthly Budget: ₹{budget}</p>
      <p>Total Expenses: ₹{totalExpenses}</p>
      <p>Remaining Budget: ₹{remaining >= 0 ? remaining : 0}</p>
      {progress > 100 && (
        <p style={{ color: "red", fontWeight: "bold" }}>⚠️ You are over budget!</p>
      )}
    </div>
  );
}

export default SummaryCard;
