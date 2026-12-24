package com.stockmaket.backend.Service;

import com.stockmaket.backend.Model.StockPrice;
import com.stockmaket.backend.Repository.StockPriceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SMAService {

    @Autowired
    StockPriceRepository stockPriceRepository;
    public double calculateSMA(String symbol, int period) {

        List<StockPrice> prices =
                stockPriceRepository
                        .findByStockSymbolOrderByDateDesc(symbol);

        if (prices.size() < period) {
            throw new RuntimeException("Insufficient price data");
        }

        double sum = 0.0;

        for (int i = 0; i < period; i++) {
            sum += prices.get(i).getClose().doubleValue();
        }

        return sum / period;
    }
}
