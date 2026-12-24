import { useState, useEffect } from "react";
import { useStock } from "../context/StockContext";

function HistoricalData() {
  const { selectedStock } = useStock();

  const [history, setHistory] = useState([]);
  const [from, setFrom] = useState("");
  const [to, setTo] = useState("");
  const [appliedRange, setAppliedRange] = useState(null);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");

  const symbol = selectedStock?.symbol;

  // Database se saved history lana
 const getHistory = async () => {
  const response = await fetch(
    `http://localhost:8080/api/stock-price/${symbol}/history`
  );

  // Database mein abhi koi record nahi hai
  if (response.status === 404) {
    return [];
  }

  if (!response.ok) {
    throw new Error("Historical data load nahi hua.");
  }

  return await response.json();
};

  // Stock change hone par saved history load karna
 useEffect(() => {
  let cancelled = false;

  setHistory([]);
  setError("");
  setAppliedRange(null);
  setFrom("");
  setTo("");
  setLoading(false);

  if (!symbol) return;

  const loadHistory = async () => {
    setLoading(true);

    try {
      const data = await getHistory();

      if (!cancelled) {
        setHistory(data);
      }
    } catch (err) {
      if (!cancelled) {
        setError(err.message);
      }
    } finally {
      if (!cancelled) {
        setLoading(false);
      }
    }
  };

  loadHistory();

  return () => {
    cancelled = true;
  };
}, [symbol]);

  // TejHQ se data fetch aur save karna
 const handleFilter = async () => {
  if (!symbol) {
    setError("Please select a stock first.");
    return;
  }

  if (!from || !to || from > to) {
    setError("Please select a valid date range.");
    return;
  }

  setLoading(true);
  setError("");

  try {
    const params = new URLSearchParams({ from, to });

    // Step 1: TejHQ se data fetch aur DB mein save
    const response = await fetch(
      `http://localhost:8080/api/stock-price/${symbol}/fetch?${params}`,
      { method: "POST" }
    );

    if (!response.ok) {
      throw new Error("Historical prices fetch ya save nahi hue.");
    }

    // Step 2: Updated data database se lana
    const data = await getHistory();

    // Step 3: Table update karna
    setHistory(data);
    setAppliedRange({ from, to });

  } catch (err) {
    setError(err.message);
  } finally {
    setLoading(false);
  }
};

  // Selected date range ke records
 const filteredHistory = history.filter((item) => {
  if (!appliedRange) return true;

  return (
    item.date >= appliedRange.from &&
    item.date <= appliedRange.to
  );
});

  return (
    <div className="page historical-page">

      <div className="overview-heading">
        <div>
          <h1>Historical Stock Data</h1>
          <p>Explore historical stock prices and trading volume.</p>
        </div>
      </div>

      <div className="history-stock-card">
        <div>
          <span>SELECTED STOCK</span>
          <h2>
            {selectedStock?.companyName || "No Stock Selected"}
          </h2>
          <p>
            {symbol
              ? "Historical prices for selected stock"
              : "Search a stock to view historical data."}
          </p>
        </div>
        <strong>{symbol || "---"}</strong>
      </div>

      <div className="history-filter-card">
        <div>
          <h3>Date Range</h3>
          <p>Select a period to explore historical prices.</p>
        </div>

        <div className="history-filters">
          <input
            type="date"
            aria-label="From date"
            value={from}
            onChange={(e) => setFrom(e.target.value)}
          />

          <input
            type="date"
            aria-label="To date"
            value={to}
            onChange={(e) => setTo(e.target.value)}
          />

          <button
            onClick={handleFilter}
            disabled={!symbol || loading}
          >
            {loading ? "Loading..." : "Apply Filter"}
          </button>
        </div>
      </div>

      {error && <p className="error-message">{error}</p>}

      <div className="history-table-card">
        <div className="history-table-heading">
          <h2>Price History</h2>
          <span>{filteredHistory.length} Records</span>
        </div>

        <div className="table-wrapper">
          <table className="history-table">
            <thead>
              <tr>
                <th>Date</th>
                <th>Open</th>
                <th>High</th>
                <th>Low</th>
                <th>Close</th>
                <th>Volume</th>
              </tr>
            </thead>

            <tbody>
              {filteredHistory.map((item, index) => (
                <tr key={item.id ?? index}>
                  <td>{item.date}</td>
                  <td>{item.open}</td>
                  <td>{item.high}</td>
                  <td>{item.low}</td>
                  <td>{item.close}</td>
                  <td>{item.volume}</td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>

        {!loading && filteredHistory.length === 0 && (
          <p className="history-note">
            {symbol
              ? "No historical records available."
              : "Select a stock to view historical records."}
          </p>
        )}
      </div>

    </div>
  );
}

export default HistoricalData;