package com.example.tiny.service;

import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.example.tiny.entity.TinyUrl;
import com.example.tiny.repository.TinyUrlRepository;

@Service
public class TinyUrlService {

    private final TinyUrlRepository repository;

    public TinyUrlService(TinyUrlRepository repository) {
        this.repository = repository;
    }

    public String generateShortUrl(String longUrl) {

        Optional<TinyUrl> existing = repository.findByLongUrl(longUrl);

        if (existing.isPresent()) {
            return existing.get().getShortCode();
        }

        String shortCode = UUID.randomUUID()
                .toString()
                .substring(0, 8);

        TinyUrl url = new TinyUrl();
        url.setLongUrl(longUrl);
        url.setShortCode(shortCode);

        repository.save(url);

        return shortCode;
    }

    public String getLongUrl(String shortCode) {

        TinyUrl url = repository.findByShortCode(shortCode)
                .orElseThrow(() ->
                        new RuntimeException("Short URL not found"));

        return url.getLongUrl();
    }
}