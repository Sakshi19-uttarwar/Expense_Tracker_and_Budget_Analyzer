import { useState } from "react";

function AddTransaction({ onAdd }) {
  const [amount, setAmount] = useState("");
  const [type, setType] = useState("EXPENSE");
  const [category, setCategory] = useState("");

  const handleAdd = () => {
    if (amount === "" || category === "") return;

    onAdd({
      amount: Number(amount),
      type,
      category,
    });

    setAmount("");
    setCategory("");
  };

  return (
    <div>
      <h2>Add Transaction</h2>

      <select value={type} onChange={(e) => setType(e.target.value)}>
        <option value="INCOME">Income</option>
        <option value="EXPENSE">Expense</option>
      </select>

      <br /><br />

      <input
        type="text"
        placeholder="Category (Food, Rent...)"
        value={category}
        onChange={(e) => setCategory(e.target.value)}
      />

      <br /><br />

      <input
        type="number"
        placeholder="Amount"
        value={amount}
        onChange={(e) => setAmount(e.target.value)}
      />

      <br /><br />

      <button onClick={handleAdd}>Add</button>
    </div>
  );
}

export default AddTransaction;
