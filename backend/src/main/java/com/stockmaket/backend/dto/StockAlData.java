package com.stockmaket.backend.dto;

import com.stockmaket.backend.Model.Stock;
import com.stockmaket.backend.Model.StockPrice;
import lombok.Data;


import java.util.List;

@Data
public class StockAlData {

    private Stock stock;
    private List<StockPrice> stockPrices;
    private double rsi;
    private double sma;
    private double ema;
    private double macd;
    private StockNewsResponse news;
}
