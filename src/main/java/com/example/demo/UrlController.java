package com.example.demo;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.net.URISyntaxException;

@RestController
public class UrlController {

    private final UrlRepository repository;

    public UrlController(UrlRepository repository) {
        this.repository = repository;
    }

    @PostMapping("/shorten")
    public ResponseEntity<String> shorten(@RequestBody String longUrl) {
        String url = longUrl.trim();
        if (!isValid(url)) {
            return ResponseEntity.badRequest().body("Invalid URL");
        }
        UrlMapping saved = repository.save(new UrlMapping(url));
        return ResponseEntity.ok(String.valueOf(saved.getId()));
    }

    static boolean isValid(String url) {
        if (url.length() > 2048) {
            return false;
        }
        try {
            URI uri = new URI(url);
            String scheme = uri.getScheme();
            boolean web = "http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme);
            return web && uri.getHost() != null;
        } catch (URISyntaxException e) {
            return false;
        }
    }

    @GetMapping("/{code}")
    public ResponseEntity<Void> redirect(@PathVariable Long code) {
        return repository.findById(code)
                .map(m -> {
                    if (m.isExpired()) {
                        return ResponseEntity.status(410).<Void>build();
                    }
                    return ResponseEntity.status(302)
                            .header("Location", m.getLongUrl())
                            .<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}