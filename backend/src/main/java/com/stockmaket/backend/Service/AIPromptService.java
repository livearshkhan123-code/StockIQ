
package com.stockmaket.backend.Service;
import com.stockmaket.backend.Model.StockPrice;
import com.stockmaket.backend.dto.StockAlData;
import org.springframework.stereotype.Service;


    @Service
    public class AIPromptService {

        public String createPrompt(StockAlData data) {

            StringBuilder prompt = new StringBuilder();

            prompt.append("You are a professional stock market analyst.\n");

            prompt.append("Analyze the following stock using the provided data.\n\n");

            prompt.append("STOCK DETAILS:\n");
            prompt.append("Company: ")
                    .append(data.getStock().getCompanyName()).append("\n");
            prompt.append("Symbol: ")
                    .append(data.getStock().getSymbol()).append("\n");
            prompt.append("Sector: ")
                    .append(data.getStock().getSector()).append("\n\n");

            prompt.append("HISTORICAL PRICES:\n");

            for (StockPrice price : data.getStockPrices()) {

                prompt.append("Date: ")
                        .append(price.getDate());

                prompt.append(", Close: ")
                        .append(price.getClose());

                prompt.append(", Volume: ")
                        .append(price.getVolume());

                prompt.append("\n");
            }

            prompt.append("\nTECHNICAL INDICATORS:\n");
            prompt.append("RSI: ").append(data.getRsi()).append("\n");
            prompt.append("SMA: ").append(data.getSma()).append("\n");
            prompt.append("EMA: ").append(data.getEma()).append("\n");
            prompt.append("MACD: ").append(data.getMacd()).append("\n");

            prompt.append("\nLATEST NEWS:\n");
            prompt.append(data.getNews()).append("\n");

            prompt.append("""

                Provide analysis covering:
                1. Fundamental overview
                2. Technical analysis
                3. News impact
                4. Bullish and bearish factors
                5. Risks
                6. Short-term and long-term outlook

                Do not invent missing data.
                Clearly mention that this is informational analysis,
                not a guaranteed prediction or personalized financial advice.
                """);

            return prompt.toString();
        }
    }

