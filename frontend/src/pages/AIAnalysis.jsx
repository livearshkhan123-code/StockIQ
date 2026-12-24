
import { useState } from "react";
import { useStock } from "../context/StockContext";

function AIAnalysis() {

  const { selectedStock } = useStock();

  const [analysis, setAnalysis] = useState("");
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");

  const generateAnalysis = async () => {

    if (!selectedStock) {
      setError("Please select a stock first.");
      return;
    }

    setLoading(true);
    setError("");
    setAnalysis("");

    try {

      const response = await fetch(
        "http://localhost:8080/api/ai/analyze",
        {
          method: "POST",
          headers: {
            "Content-Type": "application/json"
          },
          body: JSON.stringify({
            symbol: selectedStock.symbol
          })
        }
      );

      const result = await response.text();

      if (!response.ok) {
        throw new Error(result || "AI Analysis failed");
      }

      setAnalysis(result);

    } catch (err) {

      setError(err.message);

    } finally {

      setLoading(false);

    }
  };

  return (
    <div className="page ai-analysis-page">

      <div className="overview-heading">
        <div>
          <h1>AI Stock Analysis</h1>
          <p>
            Get AI-powered insights about your selected stock.
          </p>
        </div>
      </div>

      {/* Selected Stock */}

      <div className="history-stock-card">

        <div>
          <span>SELECTED STOCK</span>

          <h2>
            {selectedStock
              ? selectedStock.companyName || selectedStock.name
              : "No Stock Selected"}
          </h2>

          <p>
            {selectedStock
              ? "Generate AI analysis for this company."
              : "Select a stock from Home page first."}
          </p>
        </div>

        <strong>
          {selectedStock?.symbol || "---"}
        </strong>

      </div>

      {/* AI Analysis Button */}

      <div className="ai-generate-section">

        <h2>AI Market Insights</h2>
        <br></br>

        <p>
          Analyze your selected stock using OpenRouter AI.
        </p>
        <br></br>

        <button
          onClick={generateAnalysis}
          disabled={!selectedStock || loading}
        >
          {loading ? "Generating Analysis..." : "Generate AI Analysis"}
        </button>

      </div>

      {/* Loading */}

      {loading && (
        <p>AI is analyzing the selected stock. Please wait...</p>
      )}

      {/* Error */}

      {error && (
        <div className="ai-error">
          {error}
        </div>
      )}

      {/* AI Response */}

      {analysis && (

        <div className="ai-result">

          <h2>AI Analysis Result</h2>

          <div className="ai-result-content">
            {analysis}
          </div>

        </div>

      )}

    </div>
  );
}

export default AIAnalysis;
