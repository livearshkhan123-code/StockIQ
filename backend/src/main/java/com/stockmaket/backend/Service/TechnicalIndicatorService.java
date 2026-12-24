package com.stockmaket.backend.Service;

import com.stockmaket.backend.dto.TechnicalIndicatorResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class TechnicalIndicatorService {

    @Autowired
    RSIService rsiService;

    @Autowired
    SMAService smaService;

    @Autowired
    EMAService emaService;

    @Autowired
    MACDService macdService;

   public TechnicalIndicatorResponse getAllIndicator(String symbol,int period){

       TechnicalIndicatorResponse response = new TechnicalIndicatorResponse();

       response.setRsi(rsiService.calculateRSI(symbol,period));

       response.setSma(smaService.calculateSMA(symbol,period));

       response.setEma(emaService.calculateEMA(symbol,period));

       response.setMacd(macdService.calculateMACD(symbol));

       return response;
   }

}
