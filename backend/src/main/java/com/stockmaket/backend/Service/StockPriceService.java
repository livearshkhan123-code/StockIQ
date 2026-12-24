package com.stockmaket.backend.Service;
import com.stockmaket.backend.Model.Stock;
import com.stockmaket.backend.Model.StockPrice;
import com.stockmaket.backend.Repository.StockPriceRepository;
import com.stockmaket.backend.Repository.StockRepository;
import com.stockmaket.backend.dto.TejHQPriceDto;
import com.stockmaket.backend.dto.TejHQResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Optional;

@Service
public class StockPriceService {

    @Autowired
    private StockPriceRepository stockPriceRepository;

    @Autowired
    StockRepository stockRepository;


    private final TejHQPriceService HQpriceService;

    public StockPriceService(TejHQPriceService HQpriceService){
        this.HQpriceService = HQpriceService;
    }



    public ResponseEntity<List<StockPrice>> getStockHistory(String symbol) {
        List<StockPrice> prices = stockPriceRepository.findByStockSymbol(symbol);

        if(prices.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(prices,HttpStatus.OK);
    }
    public String fetchAndSaveHistoricalPrices(String symbol,String from, String to){
        int savedCount = 0;
        int SkippedCount = 0;
         TejHQResponse responses = HQpriceService.getHistoricalPrices(symbol,from,to);
         List<TejHQPriceDto> prices = responses.getData();

        Stock stock = stockRepository.findBySymbol(symbol)
                .orElseThrow(() -> new RuntimeException("Stock not found"));
         for(TejHQPriceDto dto:prices) {
             boolean exists = stockPriceRepository.existsByStockAndDate(stock,dto.getDate());
             if(exists){
                 SkippedCount++;
                 continue;
             }
             StockPrice stockPrice = new StockPrice();
             stockPrice.setDate(dto.getDate());   // sb Constructor me H Data
             stockPrice.setOpen(dto.getOpen());
             stockPrice.setHigh(dto.getHigh());
             stockPrice.setLow(dto.getLow());
             stockPrice.setClose(dto.getClose());
             stockPrice.setLast(dto.getLast());
             stockPrice.setPrev_close(dto.getPrev_close());
             stockPrice.setVolume(dto.getVolume());
             stockPrice.setTurnover(dto.getTurnover());
             stockPrice.setTrades(dto.getTrades());
             stockPrice.setStock(stock);
             stockPriceRepository.save(stockPrice);
             savedCount++;
         }
         return "New record saved"+savedCount+ "Existing record skipped"+SkippedCount;

    }
}
