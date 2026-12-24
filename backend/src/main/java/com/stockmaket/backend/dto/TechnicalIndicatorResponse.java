package com.stockmaket.backend.dto;

import lombok.Data;

@Data
public class TechnicalIndicatorResponse {

    private double rsi;
    private double sma;
    private double ema;
    private double macd;

}
