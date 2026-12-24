package com.stockmaket.backend.Controller;

import com.stockmaket.backend.Model.Stock;
import com.stockmaket.backend.Service.StockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/stock")
@CrossOrigin(origins = "http://localhost:5173")
public class StockController {

    @Autowired
    StockService stockService;

    @GetMapping("/all")
    private ResponseEntity<List<Stock>> getAllStocks(){
        return stockService.getAllStocks();

    }
    @GetMapping("get/{id}")
    private ResponseEntity<Stock> getStockById(@PathVariable Long id){
        return stockService.getStockBYId(id);
    }

    @PostMapping("/addstock")
    private ResponseEntity<Stock> AddQuestion(@RequestBody Stock stock){
        return stockService.AddQuestion(stock);
    }
    @GetMapping("/search")
    private ResponseEntity<Stock> getBySymbol(@RequestParam String symbol){
        return stockService.getBySymbol(symbol);
    }


}
