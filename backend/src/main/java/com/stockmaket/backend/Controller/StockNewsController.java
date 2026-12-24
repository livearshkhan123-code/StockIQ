package com.stockmaket.backend.Controller;
import com.stockmaket.backend.Service.StockNewsService;
import com.stockmaket.backend.dto.StockNewsResponse;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("api/news")
@CrossOrigin(origins = "http://localhost:5173")
public class StockNewsController {
    // Constructor Injection
    private final StockNewsService stockNewsService;

    public StockNewsController(StockNewsService stockNewsService){
        this.stockNewsService = stockNewsService;
    }
         @GetMapping({"/{symbol}"})
    public StockNewsResponse getNews(@PathVariable String symbol){
        return stockNewsService.getNews(symbol);
    }
}
