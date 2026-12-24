import { useState } from "react";
import { useStock } from "../context/StockContext";

function Home() {
  const [search, setSearch] = useState("");
  const [searched, setSearched] = useState(false);
  const [result, setResult] = useState(null);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");

  const { selectedStock, setSelectedStock } = useStock();

  const handleSearch = async () => {
    const symbol = search.trim().toUpperCase();

    setSearched(true);
    setResult(null);
    setError("");

    if (!symbol) {
      setError("Please enter a stock symbol.");
      return;
    }

    setLoading(true);

    try {
      const response = await fetch(
        `http://localhost:8080/api/stock/search?symbol=${encodeURIComponent(symbol)}`
      );

      if (response.status === 404) {
        throw new Error("Stock not found.");
      }

      if (!response.ok) {
        throw new Error(`Search failed. HTTP ${response.status}`);
      }

      const stock = await response.json();

      if (!stock?.symbol) {
        throw new Error("Stock not found.");
      }

      setResult(stock);
    } catch (err) {
      setError(
        err instanceof TypeError
          ? "Backend se connection nahi ho paya."
          : err.message
      );
    } finally {
      setLoading(false);
    }
  };
    const initialStock = {
    symbol: "",
    companyName: "",
    exchange: "NSE",
    sector: "",
    industry: "",
    active: true
  };

  const [newStock, setNewStock] = useState(initialStock);
  const [saving, setSaving] = useState(false);
  const [saveMessage, setSaveMessage] = useState("");

  const handleStockChange = (e) => {
    const { name, value, type, checked } = e.target;

    setNewStock((previous) => ({
      ...previous,
      [name]: type === "checkbox"
        ? checked
        : name === "symbol"
          ? value.toUpperCase()
          : value
    }));
  };

  const handleAddStock = async (e) => {
    e.preventDefault();
    setSaveMessage("");
    setSaving(true);

    try {
      const response = await fetch(
        "http://localhost:8080/api/stock/addstock",
        {
          method: "POST",
          headers: {
            "Content-Type": "application/json"
          },
          body: JSON.stringify({
            ...newStock,
            symbol: newStock.symbol.trim()
          })
        }
      );

      if (!response.ok) {
        throw new Error(`Stock save nahi hua. HTTP ${response.status}`);
      }

      const savedStock = await response.json();

      setSaveMessage(`${savedStock.symbol} successfully saved.`);
      setNewStock(initialStock);
    } catch (err) {
      setSaveMessage(
        err instanceof TypeError
          ? "Backend se connection nahi ho paya."
          : err.message
      );
    } finally {
      setSaving(false);
    }
  };

  return (
    <div className="page home-page">
      <div className="home-welcome">
        <span className="home-tag">
          STOCK MARKET INTELLIGENCE
        </span>

        <h1>Welcome to StockIQ</h1>

        <p>
          Search, analyze and understand stock market performance
          with intelligent insights.
        </p>
      </div>

      <div className="home-search-card">
        {selectedStock && (
          <div>
            <h3>Selected Stock</h3> 
            <p>{selectedStock.symbol}</p>
            {/* <p>{selectedStock.companyName}</p> */}
          </div>
        )}

        <br></br>

        <h2>Find Your Stock</h2>

        <p>Enter a stock symbol to get started.</p>

        <div className="search-box">
          <input
            type="text"
            value={search}
            disabled={loading}
            onChange={(e) => {
              setSearch(e.target.value);
              setSearched(false);
              setError("");
              setResult(null);
            }}
            onKeyDown={(e) => {
              if (e.key === "Enter" && !loading) {
                handleSearch();
              }
            }}
            placeholder="Example: RELIANCE, TCS, INFY..."
          />

          <button onClick={handleSearch} disabled={loading}>
            {loading ? "Searching..." : "Search"}
          </button>
        </div>

        {searched && (
          <div className="search-results">
            <h3>Search Results</h3>

            {error && <p className="error-message">{error}</p>}

            {result && (
              <div className="stock-result">
                <div>
                  <strong>{result.symbol}</strong>
                  <p>{result.companyName}</p>
                </div>

                <span>{result.exchange}</span>

                <button
                  onClick={() => setSelectedStock(result)}
                >
                  Select Stock
                </button>
              </div>
            )}
          </div>
        )}
      </div>
            <form
        className="home-search-card add-stock-form"
        onSubmit={handleAddStock}
      >
        <h2>Add Stock</h2>
        <p>Enter stock details to save them in the database.</p>

        <div className="add-stock-fields">
          <label>
            Stock Symbol
            <input
              name="symbol"
              value={newStock.symbol}
              onChange={handleStockChange}
              placeholder="e.g. SBIN"
              required
            />
          </label>

          <label>
            companyName
            <input
              name="companyName"
              value={newStock.companyName}
              onChange={handleStockChange}
              placeholder="Company name"
              required
            />
          </label>

          <label>
            Exchange
            <input
              name="exchange"
              value={newStock.exchange}
              onChange={handleStockChange}
              required
            />
          </label>

          <label>
            Sector
            <input
              name="sector"
              value={newStock.sector}
              onChange={handleStockChange}
              placeholder=""
              required
            />
          </label>

          <label>
            Industry
            <input
              name="industry"
              value={newStock.industry}
              onChange={handleStockChange}
              placeholder="e.g. Public Sector "
              required
            />
          </label>

          <label className="active-stock">
            <input
              type="checkbox"
              name="active"
              checked={newStock.active}
              onChange={handleStockChange}
            />
            Active Stock
          </label>
        </div>

        <button type="submit" disabled={saving}>
          {saving ? "Saving..." : "Save Stock"}
        </button>

        {saveMessage && <p role="status">{saveMessage}</p>}
      </form>

      {/* <div className="home-info-grid">
        <div className="home-info-card">
          <span>01</span>
          <h3>Stock Analysis</h3>
          <p>
            Explore stock information and historical price performance.
          </p>
        </div> */}

        {/* <div className="home-info-card">
          <span>02</span>
          <h3>Technical Indicators</h3>
          <p>Understand RSI, EMA, SMA and MACD indicators.</p>
        </div> */}

        {/* <div className="home-info-card">
          <span>03</span>
          <h3>AI Insights</h3>
          <p>Get AI-powered stock market analysis and insights.</p>
        </div>
      </div> */}
    </div>
  );
}

export default Home;