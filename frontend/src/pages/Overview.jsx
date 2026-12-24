import { useStock } from "../context/StockContext";


function Overview() {
  const metrics = [
    // { title: "Current Price", value: "₹ —", detail: "Latest market price" },
    // { title: "Price Change", value: "—", detail: "Today's movement" },
    // { title: "Trading Volume", value: "—", detail: "Shares traded" },
    // { title: "Market Status", value: "—", detail: "Exchange status" }
  ];
  const {selectedStock} = useStock();
  
  return (
    <div className="page overview-page">

      <div className="overview-heading">
        <div>
          <h1>Stock Overview</h1>
          <p>Track stock performance and market statistics.</p>
        </div>

        <span className="market-badge">Market Intelligence</span>
      </div>

      {/* Selected Stock */}

      <div className="selected-stock-card">
        {selectedStock ? ( 
          <>
          <div>
            <span className="section-label">SELECTED STOCK</span> 
            <h2>{selectedStock.name}</h2>
            <p>{selectedStock.exchange}</p>
           </div>
           <div className="stock-symbol">
            <span>SYMBOL</span>
            <h3>{selectedStock.symbol}</h3>
            </div>
            </>
        ):(
        <div>
          <span className="section-label">SELECTED STOCK</span>
          <h2>No Stock Selected</h2>
          <p>Search a company from the Home page to view its overview.</p>
        </div>
        )}
        

        <div className="stock-symbol">
          <span>SYMBOL</span>
          <h3>---</h3>
        </div>
    
        
      </div>

      {/* Market Metrics */}

      <div className="metrics-grid">
        {metrics.map((metric, index) => (
          <div className="metric-card" key={index}>
            <p>{metric.title}</p>
            <h2>{metric.value}</h2>
            <span>{metric.detail}</span>
          </div>
        ))}
      </div>

      {/* Price Chart */}

      <div className="chart-card">
        <div className="chart-heading">
          <div>
            <h2>Price Performance</h2>
            <p>Historical stock price movement</p>
          </div>

          <span className="chart-period">1D　1W　1M　1Y</span>
        </div>

        <div className="chart-placeholder">
          <div className="chart-placeholder-content">
            <div className="chart-icon">↗</div>
            <h3>Stock Chart</h3>
            <p>Search a stock to view its price history and chart.</p>
          </div>
        </div>
      </div>

      {/* Additional Information */}

      <div className="overview-bottom-grid">

        <div className="info-card">
          <h3>Stock Information</h3>

          <div className="info-row">
            <span>company Name</span>
            <strong>{selectedStock?.companyName?? "---"}</strong>
          </div>

          <div className="info-row">
            <span>Exchange</span>
            <strong>{selectedStock?.exchange?? "---"}</strong>
          </div>

          <div className="info-row">
            <span>Industry</span>
            <strong>{selectedStock?.industry?? "---"}</strong>
          </div>

          <div className="info-row">
            <span>Sector</span>
            <strong>{selectedStock?.sector?? "---"}</strong>
          </div>
        </div>

        {/* <div className="info-card">
          <h3>Technical Analysis</h3>
          <div className="analysis-empty">
            <span>RSI</span>
            <span>EMA</span>
            <span>SMA</span>
            <span>MACD</span>
          </div>
          <p>Technical indicators will appear after selecting a stock.</p>
        </div> */}

      </div>

    </div>
  );
}

export default Overview;
