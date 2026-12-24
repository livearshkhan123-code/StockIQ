package com.stockmaket.backend.Service;

import com.stockmaket.backend.dto.AIAnalysisRequest;
import com.stockmaket.backend.dto.AIAnalysisResponse;
import com.stockmaket.backend.dto.StockAlData;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;


@RequiredArgsConstructor
@Service
public class OpenRouterService {


    @Value("${openrouter.api.url}")
    private String openrouterApiUrl;

    @Value("${openrouter.api.key}")
    private String openrouterApiKey;

    @Value("${openrouter.api.model}")
    private String openrouterModel;

    private final StockAIDataService stockAIDataService;
    private final AIPromptService aiPromptService;
    private final RestClient restClient;

//    public OpenRouterService(StockAIDataService stockAIDataService, AIPromptService aiPromptService, RestClient restClient)
//    {
//        this.stockAIDataService = stockAIDataService;
//        this.aiPromptService = aiPromptService;
//        this.restClient = restClient;
//    }
    public AIAnalysisResponse analysisStock(AIAnalysisRequest request){
        System.out.println("API Key Loaded: "
                + (openrouterApiKey != null && !openrouterApiKey.isBlank()));
                request.setModel(openrouterModel);
        System.out.println(
                "Authorization Header: Bearer "
                        + (openrouterApiKey.startsWith("sk-or-")
                        ? "Key format OK"
                        : "Key format incorrect")
        );

        try {
            return RestClient.create()
                    .post()
                    .uri("https://openrouter.ai/api/v1/chat/completions")
                    .header("Authorization",
                            "Bearer " + openrouterApiKey.trim())
                    .header("Content-Type", "application/json")
                    .body(request)
                    .retrieve()
                    .body(AIAnalysisResponse.class);
        } catch (Exception e){

            e.printStackTrace();

            Throwable cause = e;

            while (cause != null) {
                System.out.println("ERROR TYPE: "
                        + cause.getClass().getName());

                System.out.println("ERROR MESSAGE: "
                        + cause.getMessage());

                cause = cause.getCause();
            }

            throw e;

        }
    }
    public String testOpenRouter() {

        return RestClient.create()
                .get()
                .uri("https://openrouter.ai/api/v1/key")
                .header("Authorization",
                        "Bearer " + openrouterApiKey.trim())
                .retrieve()
                .body(String.class);

    }
    public String getAIContent(AIAnalysisResponse response){
        return response.getChoices()
                .get(0)
                .getMessage()
                .getContent();
    }
    public String analyzeSelectedStock(String symbol) {

        // Fetch all stock data
        StockAlData stockData =
                stockAIDataService.getStockAllData(symbol);

        // Convert stock data into AI prompt
        String prompt =
                aiPromptService.createPrompt(stockData);

        // Create OpenRouter request
        AIAnalysisRequest request = new AIAnalysisRequest();

        request.setModel(openrouterModel);

        AIAnalysisRequest.Message message =
                new AIAnalysisRequest.Message();

        message.setRole("user");
        message.setContent(prompt);

        request.setMessages(List.of(message));

        // Call OpenRouter API
        AIAnalysisResponse response = analysisStock(request);

        // Extract actual AI answer
        return getAIContent(response);
    }

}
