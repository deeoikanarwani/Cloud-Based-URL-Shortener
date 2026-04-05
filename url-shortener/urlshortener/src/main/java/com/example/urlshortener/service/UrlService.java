package com.example.urlshortener.service;

import com.example.urlshortener.model.Url;
import com.example.urlshortener.repository.UrlRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class UrlService {

    private final UrlRepository repository;

    public UrlService(UrlRepository repository) {
        this.repository = repository;
    }

    // 🔥 Create short URL
    public String shortenUrl(String originalUrl, String userIp) {

        String shortUrl = UUID.randomUUID().toString().substring(0, 6);

        Url url = new Url(originalUrl, shortUrl, userIp);

        repository.save(url);

        return shortUrl;
    }

    // 🔥 Get and update click count
    public Optional<Url> getAndUpdate(String shortUrl) {

        Optional<Url> urlOpt = repository.findByShortUrl(shortUrl);

        if (urlOpt.isPresent()) {
            Url url = urlOpt.get();
            url.setClickCount(url.getClickCount() + 1);
            repository.save(url);
        }

        return urlOpt;
    }
}