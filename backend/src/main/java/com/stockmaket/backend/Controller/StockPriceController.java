package com.stockmaket.backend.Controller;
import com.stockmaket.backend.Model.StockPrice;
import com.stockmaket.backend.Service.StockPriceService;
import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.ResponseEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/api/stock-price")
public class StockPriceController {

    @Autowired
    private StockPriceService stockPriceService;

    @GetMapping("/{symbol}/history")
    public ResponseEntity<List<StockPrice>> getStockHistory(@PathVariable String symbol){
        return stockPriceService.getStockHistory(symbol);
    }
    @PostMapping("{symbol}/fetch")
    public ResponseEntity<String> fetchAndSaveHistoricalPrices(
            @PathVariable String symbol,
            @RequestParam String from,
             @RequestParam String to){
         String result =  stockPriceService.fetchAndSaveHistoricalPrices(symbol,from,to);
          return ResponseEntity.ok(result);
    }
}
