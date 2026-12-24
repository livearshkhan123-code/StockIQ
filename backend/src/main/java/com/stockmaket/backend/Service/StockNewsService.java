package com.stockmaket.backend.Service;

import com.stockmaket.backend.Repository.StockRepository;
import com.stockmaket.backend.dto.StockNewsResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class StockNewsService {

    @Value("${marketaux.api.key}")
    private String apiKey;

    @Value("${marketaux.api.url}")
    private String apiUrl;

    private final RestClient restClient;
    private final StockRepository stockRepository;


    // Constructiion Injection;
    public StockNewsService(
            RestClient.Builder builder,
            StockRepository stockRepository){
        this.restClient = builder.build();
        this.stockRepository  = stockRepository;
    }
    public StockNewsResponse getNews(String symbol){

        stockRepository.findBySymbol(symbol)
                .orElseThrow(() -> new RuntimeException ("Stock Not Found"));
        String MarketPlace = symbol + ".NS";

        StockNewsResponse response = restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .scheme("https")
                        .host("api.marketaux.com")
                        .path("/v1/news/all")
                        .queryParam("symbols",MarketPlace)
                        .queryParam("api_token", apiKey)
                        .queryParam("limit", 10)
                        .build())
                .retrieve()
                .body(StockNewsResponse.class);
        return response;
    }
}
