package com.stockmaket.backend.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class StockNewsResponse {
    private List<Article> data;

    @Data
    public static class Article{
        private String uuid;
        private String title;
        private String description;
        private String url;
        private String source;

        @JsonProperty("image_url")
        private String imageUrl;

        @JsonProperty("published_at")
        private String publishedAt;
    }

}
