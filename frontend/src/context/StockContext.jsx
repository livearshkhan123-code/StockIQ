
import { createContext, useContext, useState } from "react";

const StockContext = createContext();

export function StockProvider({ children }) {
  const [selectedStock, setSelectedStock] = useState(null);

  return (
    <StockContext.Provider
      value={{ selectedStock, setSelectedStock }}
    >
      {children}
    </StockContext.Provider>
  );
}

export function useStock() {
  return useContext(StockContext);
}
