package com.example.demo;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class UrlController {

    private final UrlRepository repository;

    public UrlController(UrlRepository repository) {
        this.repository = repository;
    }

    @PostMapping("/shorten")
    public String shorten(@RequestBody String longUrl) {
        UrlMapping saved = repository.save(new UrlMapping(longUrl));
        return String.valueOf(saved.getId());
    }

    @GetMapping("/{code}")
    public ResponseEntity<Void> redirect(@PathVariable Long code) {
        return repository.findById(code)
                .map(m -> ResponseEntity.status(302)
                        .header("Location", m.getLongUrl())
                        .<Void>build())
                .orElse(ResponseEntity.notFound().build());
    }
}