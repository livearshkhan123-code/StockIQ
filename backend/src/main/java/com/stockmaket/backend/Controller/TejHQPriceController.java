package com.stockmaket.backend.Controller;

import com.stockmaket.backend.Service.TejHQPriceService;
import com.stockmaket.backend.dto.TejHQResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/stock")
public class TejHQPriceController {
    // Constructor Injection
    private final TejHQPriceService priceService;

    public TejHQPriceController(TejHQPriceService priceService){
        this.priceService = priceService;
    }

    @GetMapping("/historical")
    public TejHQResponse getHistoricalPrices(
            @RequestParam String symbol,
            @RequestParam String from,
            @RequestParam String to){

        return priceService.getHistoricalPrices(symbol,from,to);
    }
}
