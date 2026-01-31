import React from "react";
import "./App.css"; // For pulse animation

function BudgetProgress({ progress }) {
  return (
    <div style={{
      marginBottom: "10px",
      border: "1px solid #000",
      width: "100%",
      height: "25px",
      borderRadius: "5px",
      overflow: "hidden",
      boxShadow: "0 2px 5px rgba(0,0,0,0.2)"
    }}>
      <div
        className={progress > 100 ? "pulse" : ""}
        style={{
          width: `${progress}%`,
          height: "100%",
          background: progress > 100
            ? "linear-gradient(to right, red, darkred)"
            : "linear-gradient(to right, #4caf50, #81c784)",
          borderRadius: "5px",
          transition: "width 0.5s, background 0.5s",
        }}
      ></div>
    </div>
  );
}

export default BudgetProgress;
