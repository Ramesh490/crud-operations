package com.example.tiny.dto;

public class TinyUrlResponse {

    private String shortUrl;

    public TinyUrlResponse(String shortUrl) {
        this.shortUrl = shortUrl;
    }

    public String getShortUrl() {
        return shortUrl;
    }
}