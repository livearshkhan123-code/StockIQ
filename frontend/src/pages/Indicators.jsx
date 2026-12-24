import { useState, useEffect } from "react";
import { useStock } from "../context/StockContext";

function Indicators() {
  const { selectedStock } = useStock();
  const symbol = selectedStock?.symbol;

  const [period, setPeriod] = useState("14");
  const [values, setValues] = useState(null);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");

  const indicators = [
    {
      name: "RSI",
      key: "rsi",
      fullName: "Relative Strength Index",
      description: "Measures the speed and magnitude of price movements."
    },
    {
      name: "EMA",
      key: "ema",
      fullName: "Exponential Moving Average",
      description: "Gives more weight to recent stock prices."
    },
    {
      name: "SMA",
      key: "sma",
      fullName: "Simple Moving Average",
      description: "Calculates the average stock price over a period."
    },
    {
      name: "MACD",
      key: "macd",
      fullName: "Moving Average Convergence Divergence",
      description: "Helps understand momentum and trend direction."
    }
  ];

  // Backend se calculated indicators lana
  const fetchIndicators = async (selectedPeriod, signal) => {
    if (!symbol) return;

    setLoading(true);
    setError("");
    setValues(null);

    try {
      const response = await fetch(
        `http://localhost:8080/api/indicators/${encodeURIComponent(symbol)}?period=${selectedPeriod}`,
        { signal }
      );

      if (!response.ok) {
        throw new Error(
          "Indicators calculate nahi hue. Historical data aur period check karo."
        );
      }

      const data = await response.json();
      setValues(data);
    } catch (err) {
      if (err.name !== "AbortError") {
        setError(err.message);
      }
    } finally {
      if (!signal?.aborted) {
        setLoading(false);
      }
    }
  };

  // Selected stock change hone par default period se API call
  useEffect(() => {
    const controller = new AbortController();

    setValues(null);
    setError("");
    setPeriod("14");
    setLoading(false);

    if (symbol) {
      fetchIndicators(14, controller.signal);
    }

    return () => controller.abort();
  }, [symbol]);

  const handleCalculate = () => {
    const selectedPeriod = Number(period);

    if (!Number.isInteger(selectedPeriod) || selectedPeriod < 1) {
      setError("Please enter a valid positive period.");
      return;
    }

    fetchIndicators(selectedPeriod);
  };

  return (
    <div className="page indicators-page">
      <div className="overview-heading">
        <div>
          <h1>Technical Indicators</h1>
          <p>Analyze stock trends using technical indicators.</p>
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
              ? "Technical analysis for selected stock."
              : "Select a stock to view technical analysis."}
          </p>
        </div>
        <strong>{symbol || "---"}</strong>
      </div>

      <div className="history-filter-card">
        <div>
          <h3>Indicator Period</h3>
          <p>Select the period for indicator calculation.</p>
        </div>

        <div className="history-filters">
          <input
            type="number"
            min="1"
            step="1"
            value={period}
            onChange={(e) => setPeriod(e.target.value)}
            aria-label="Indicator period"
            disabled={loading}
          />

          <button
            onClick={handleCalculate}
            disabled={!symbol || loading}
          >
            {loading ? "Calculating..." : "Calculate"}
          </button>
        </div>
      </div>

      {error && <p className="error-message">{error}</p>}

      <div className="indicator-grid">
        {indicators.map((indicator) => (
          <div className="indicator-card" key={indicator.name}>
            <div className="indicator-card-top">
              <span>{indicator.name}</span>
              <span className="indicator-status">
                {loading ? "Loading" : values ? "Calculated" : "Awaiting Data"}
              </span>
            </div>

            <h3>{indicator.fullName}</h3>
            <p>{indicator.description}</p>

            <div className="indicator-value">
              <span>Calculated Value</span>
              <strong>
                {values?.[indicator.key] != null
                  ? Number(values[indicator.key]).toFixed(2)
                  : "---"}
              </strong>
            </div>
          </div>
        ))}
      </div>

      <div className="indicator-info-card">
        <h3>Understanding Technical Analysis</h3>
        <p>
          Technical indicators help evaluate price trends, momentum
          and possible market direction. Values will appear when
          sufficient historical data is available.
        </p>
      </div>
    </div>
  );
}

export default Indicators;