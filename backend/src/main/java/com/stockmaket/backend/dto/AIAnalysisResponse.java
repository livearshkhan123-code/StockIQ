package com.stockmaket.backend.dto;

import ch.qos.logback.core.joran.action.AppenderRefAction;
import lombok.Data;


import java.util.List;

@Data
public class AIAnalysisResponse {

    private List<Choice> choices;

    @Data
    public static class Choice{

        private Message message;

    }
    @Data
    public static class Message{

        private String role;
        private String content;
    }




}
