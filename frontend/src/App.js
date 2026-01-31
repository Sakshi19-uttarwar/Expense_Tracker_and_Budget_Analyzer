import { useState } from "react";
import AddTransaction from "./AddTransaction";
import TransactionList from "./TransactionList";
import SummaryCard from "./SummaryCard";
import BudgetProgress from "./BudgetProgress";

function App() {
  const [budget, setBudget] = useState(0);
  const [expenses, setExpenses] = useState([
    { name: "Food", amount: 500 },
    { name: "Transport", amount: 200 },
    { name: "Shopping", amount: 800 },
  ]);

  const totalExpenses = expenses.reduce((acc, exp) => acc + exp.amount, 0);
  const progress = budget > 0 ? (totalExpenses / budget) * 100 : 0;

  const handleAddExpense = (expense) => {
    setExpenses([...expenses, expense]);
  };

  return (
    <div style={{ maxWidth: "500px", margin: "auto", padding: "20px", fontFamily: "sans-serif" }}>
      <h2 style={{ textAlign: "center", marginBottom: "20px" }}>Expense Tracker 💰</h2>

      {/* Monthly Budget Input Card */}
      <div style={{ border: "1px solid #ccc", padding: "15px", borderRadius: "8px", marginBottom: "20px" }}>
        <input
          type="number"
          value={budget}
          onChange={(e) => setBudget(Number(e.target.value))}
          placeholder="Enter your monthly budget"
          style={{ padding: "10px", width: "100%", boxSizing: "border-box", fontSize: "16px" }}
        />
      </div>

      {/* Add Transaction Card */}
      <div style={{ border: "1px solid #ccc", padding: "15px", borderRadius: "8px", marginBottom: "20px" }}>
        <AddTransaction onAdd={handleAddExpense} />
      </div>

      {/* Expenses List Card */}
      <div style={{ border: "1px solid #ccc", padding: "15px", borderRadius: "8px", marginBottom: "20px" }}>
        <TransactionList expenses={expenses} />
      </div>

      {/* Summary + Progress Card */}
      <div style={{ border: "1px solid #ccc", padding: "15px", borderRadius: "8px", marginBottom: "20px" }}>
        <SummaryCard budget={budget} totalExpenses={totalExpenses} />
        <BudgetProgress progress={progress} />
      </div>
    </div>
  );
}

export default App;
