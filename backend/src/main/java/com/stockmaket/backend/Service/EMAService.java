package com.stockmaket.backend.Service;

import com.stockmaket.backend.Model.StockPrice;
import com.stockmaket.backend.Repository.StockPriceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class EMAService {

    @Autowired
    StockPriceRepository stockPriceRepository;
    public double calculateEMA(String symbol, int period) {

        List<StockPrice> prices =
                stockPriceRepository
                        .findByStockSymbolOrderByDateDesc(symbol);

        if (prices.size() < period) {
            throw new RuntimeException("Insufficient price data");
        }

        Collections.reverse(prices);  // oldest to latest data

        double multiplier = 2.0 / (period + 1);

        double ema = 0.0;

        for (int i = 0; i < period; i++) {
            ema += prices.get(i).getClose().doubleValue();
        }

        ema = ema / period;

        for (int i = period; i < prices.size(); i++) {

            double closePrice =
                    prices.get(i).getClose().doubleValue();

            ema = (closePrice - ema) * multiplier + ema;
        }

        return ema;
    }
}
