package com.stockmaket.backend.Service;

import com.stockmaket.backend.Model.StockPrice;
import com.stockmaket.backend.Repository.StockPriceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class RSIService {

    @Autowired
    StockPriceRepository stockPriceRepository;


    public double calculateRSI(String symbol, int period) {
        List<StockPrice> prices = stockPriceRepository.findByStock_SymbolOrderByDateAsc(symbol);
        List<Double> closePrice = new ArrayList<>();
        for(StockPrice price:prices){
            closePrice.add(price.getClose().doubleValue());

        }

        if(closePrice.size()<=period){
            throw new RuntimeException("Not enough historical data to calculate RSI");
        }
        // Double ek Wrapper Class hai mtlb value object ke form me store h

        List<Double> gains = new ArrayList<>();
        List<Double> losses = new ArrayList<>();

        for(int i=1;i<closePrice.size();i++){
            double changes = closePrice.get(i)-closePrice.get(i-1);  // current close - previous close then add in gains and losses

            if(changes>0){
                gains.add(changes);
                losses.add(0.0);
            }else {
                gains.add(0.0);
                losses.add(Math.abs(changes));
            }
        }


        double avgGain = 0;
        double avgLoss = 0;

        for (int i = 0; i < period; i++) {
            avgGain += gains.get(i);
            avgLoss += losses.get(i);
        }

        avgGain = avgGain / period;
        avgLoss = avgLoss / period;

        // Wilder's Smoothing

        for (int i = period; i < gains.size(); i++) {

            avgGain = ((avgGain * (period - 1))
                    + gains.get(i)) / period;

            avgLoss = ((avgLoss * (period - 1))
                    + losses.get(i)) / period;
        }

        // RSI Calculation

        if (avgGain == 0 && avgLoss == 0) {
            return 50;
        }

        if (avgLoss == 0) {
            return 100;
        }

        double rs = avgGain / avgLoss;

        double rsi = 100 - (100 / (1 + rs));

        return rsi;
    }
}