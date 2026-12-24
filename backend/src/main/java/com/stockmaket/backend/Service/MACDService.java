package com.stockmaket.backend.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MACDService {

    @Autowired
    EMAService emaService;
    public double calculateMACD(String symbol){
        double ema1 = emaService.calculateEMA(symbol,12);
        double ema26 = emaService.calculateEMA(symbol,24);
        return ema1-ema26;
    }
}

