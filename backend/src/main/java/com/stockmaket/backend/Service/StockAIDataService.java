package com.stockmaket.backend.Service;
import com.stockmaket.backend.Model.Stock;
import com.stockmaket.backend.Model.StockPrice;
import com.stockmaket.backend.Repository.StockPriceRepository;
import com.stockmaket.backend.Repository.StockRepository;
import com.stockmaket.backend.dto.StockAlData;
import com.stockmaket.backend.dto.StockNewsResponse;
import com.stockmaket.backend.dto.TechnicalIndicatorResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import java.util.List;

@RequiredArgsConstructor
@Service
public class StockAIDataService {


    private final StockRepository stockRepository;
    private final StockPriceRepository stockPriceRepository;
    private final TechnicalIndicatorService technicalIndicatorService;
    private final StockNewsService stockNewsService;


//    public  StockAIDataService(
//            StockRepository stockRepository,StockPriceRepository stockPriceRepository,
//             TechnicalIndicatorService technicalIndicatorService,StockNewsService stockNewsService){
//           this.stockRepository=stockRepository;
//           this.stockPriceRepository=stockPriceRepository;
//           this.technicalIndicatorService=technicalIndicatorService;
//           this.stockNewsService=stockNewsService;
//
//    }

    public StockAlData getStockAllData(String symbol){

        // 1. Fetch Stock details
        Stock stock = stockRepository.findBySymbol(symbol).orElseThrow(() -> new RuntimeException("Stock not found"+symbol));

        // 2. Fetch Historical Prices
        List<StockPrice> prices = stockPriceRepository.findByStockSymbolOrderByDateDesc(symbol);

        // 3. calculate Technical Indicator
        TechnicalIndicatorResponse response = technicalIndicatorService.getAllIndicator(symbol,14);

        // 4.News
        StockNewsResponse news = null;
        try {
            stockNewsService.getNews(symbol);
        }
        catch (Exception e){
            System.out.println("News unavailable" +e.getMessage());
        }

        //4.Combined all data
        StockAlData data = new StockAlData();
        data.setStock(stock);
        data.setStockPrices(prices);
        data.setRsi(response.getRsi());
        data.setEma(response.getEma());
        data.setSma(response.getSma());
        data.setMacd(response.getMacd());
        data.setNews(news);

        return data;
    }

}
