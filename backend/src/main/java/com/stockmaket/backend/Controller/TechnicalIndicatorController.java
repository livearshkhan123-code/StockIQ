package com.stockmaket.backend.Controller;

import com.stockmaket.backend.Service.RSIService;
import com.stockmaket.backend.Service.TechnicalIndicatorService;
import com.stockmaket.backend.dto.TechnicalIndicatorResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/indicators")
@CrossOrigin(origins = "http://localhost:5173")
public class TechnicalIndicatorController {

    @Autowired
    TechnicalIndicatorService technicalIndicatorService;

    @GetMapping("/{symbol}")
    public ResponseEntity<TechnicalIndicatorResponse> getAllIndicator(@PathVariable String symbol,@RequestParam int period){
        TechnicalIndicatorResponse response  = technicalIndicatorService.getAllIndicator(symbol,period);
        return ResponseEntity.ok(response);

    }
}
