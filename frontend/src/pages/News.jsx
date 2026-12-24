
import { useEffect, useState } from "react";
import { useStock } from "../context/StockContext";

function News() {

  const { selectedStock } = useStock();

  const [news, setNews] = useState([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");

  useEffect(() => {

    if (!selectedStock) {
      setNews([]);
      setError("");
      return;
    }

    const fetchNews = async () => {

      setLoading(true);
      setError("");

      try {

        const response = await fetch(
          `http://localhost:8080/api/news/${encodeURIComponent(selectedStock.symbol)}`
        );

        if (!response.ok) {
          throw new Error("Unable to fetch company news");
        }

        const result = await response.json();

        setNews(result.data || []);

      } catch (err) {

        setError(err.message);
        setNews([]);

      } finally {

        setLoading(false);

      }
    };

    fetchNews();

  }, [selectedStock?.symbol]);

  const formatDate = (date) => {

    if (!date) return "Date unavailable";

    return new Date(date).toLocaleDateString("en-IN", {
      day: "numeric",
      month: "short",
      year: "numeric"
    });

  };

  return (
    <div className="page news-page">

      <div className="overview-heading">
        <div>
          <h1>Company News</h1>
          <p>Stay updated with the latest stock market and company news.</p>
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
              ? "Latest news related to selected company."
              : "Select a stock to explore its latest news."}
          </p>
        </div>

        <strong>
          {selectedStock?.symbol || "---"}
        </strong>
      </div>

      {/* News Header */}

      <div className="news-section-heading">
        <div>
          <h2>Latest News</h2>
          <p>Recent updates and financial developments</p>
        </div>

        <span className="news-live-badge">News Feed</span>
      </div>

      {/* Loading */}

      {loading && (
        <p>Loading company news...</p>
      )}

      {/* Error */}

      {!loading && error && (
        <p>{error}</p>
      )}

      {/* No Stock Selected */}

      {!selectedStock && (
        <p>Please select a stock from the Home page first.</p>
      )}

      {/* News Cards */}

      {!loading && !error && news.length > 0 && (

        <div className="news-list">

          {news.map((item) => (

            <div className="news-card" key={item.uuid}>

              <div className="news-card-header">

                <span className="news-category">
                  {item.source || "Company News"}
                </span>

                <span className="news-date">
                  {formatDate(item.publishedAt)}
                </span>

              </div>

              {item.imageUrl && (
                <img
                  src={item.imageUrl}
                  alt="News"
                  className="news-image"
                />
              )}

              <h3>{item.title}</h3>

              <p>
                {item.description || "No description available."}
              </p>

              <div className="news-card-footer">

                <span>{item.source}</span>

                {item.url && (
                  <a
                    href={item.url}
                    target="_blank"
                    rel="noopener noreferrer"
                  >
                    Read Full Article ↗
                  </a>
                )}

              </div>

            </div>

          ))}

        </div>

      )}

      {/* Empty News */}

      {!loading && !error && selectedStock && news.length === 0 && (
        <p>No news available for this stock.</p>
      )}

      <div className="news-disclaimer">
        <strong>News Updates</strong>

        <p>
          Company-related news is fetched from the Marketaux API
          based on the selected stock.
        </p>
      </div>

    </div>
  );
}

export default News;
