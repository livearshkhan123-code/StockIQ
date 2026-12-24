package com.stockmaket.backend.dto;
import lombok.Data;
import java.util.List;



@Data
public class AIAnalysisRequest {
    private String model;

    public List<Message> messages;


    @Data
    public static class Message{

        private  String role;
        private  String content;
    }
}
