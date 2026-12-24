package com.stockmaket.backend.Service;

import com.stockmaket.backend.dto.TejHQResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class TejHQPriceService {

    private final RestClient restClient;

    // Constructor Injection
    public TejHQPriceService(RestClient restClient){
        this.restClient = restClient;
    }

    public TejHQResponse getHistoricalPrices(
            String symbol,String from, String to){
          return restClient.get()
                  .uri("https://api.tejhq.dev/v1/ohlcv/nse/{symbol}?from={from}&to={to}",
                          symbol,from,to)
                  .retrieve()
                  .body(TejHQResponse.class);
    }



}
