package com.example.urlshortener.controller;

import com.example.urlshortener.model.Url;
import com.example.urlshortener.service.UrlService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class UrlController {

    private final UrlService service;

    public UrlController(UrlService service) {
        this.service = service;
    }

    // 🔥 Create Short URL
    @GetMapping("/shorten")
    public String shorten(@RequestParam String url, HttpServletRequest request) {

        String userIp = request.getRemoteAddr();

        String shortCode = service.shortenUrl(url, userIp);

        return "http://localhost:8081/" + shortCode;
    }

    // 🔥 Redirect (MAIN FEATURE)
    @GetMapping("/{code}")
    public ResponseEntity<?> redirect(@PathVariable String code) {

        Optional<Url> urlOpt = service.getAndUpdate(code);

        if (urlOpt.isPresent()) {
            return ResponseEntity
                    .status(302)
                    .location(URI.create(urlOpt.get().getOriginalUrl()))
                    .build();
        }

        return ResponseEntity.notFound().build();
    }
}