package com.stockmaket.backend.Controller;

import com.stockmaket.backend.Service.OpenRouterService;
import com.stockmaket.backend.dto.AIAnalysisRequest;
import com.stockmaket.backend.dto.AIAnalysisResponse;
import com.stockmaket.backend.dto.StockAIAnalysisRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.CrossOrigin;

@RestController
@RequestMapping("/api/ai")
@CrossOrigin(origins = "http://localhost:5173")
public class AIAnalysisController {

    // FIELD INJECTION
    @Autowired
    private OpenRouterService openRouterService;

    @PostMapping("/analyze")
    public String analyzeStock(@RequestBody StockAIAnalysisRequest request){
         return openRouterService.analyzeSelectedStock(request.getSymbol());

    }
    @GetMapping("/test-openrouter")
    public String testOpenRouter() {
        return openRouterService.testOpenRouter();
    }


}
