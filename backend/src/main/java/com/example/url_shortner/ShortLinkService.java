package com.example.url_shortner;

import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

@Service
public class ShortLinkService {

    private final ShortLinkRepository repository;

    public ShortLinkService(ShortLinkRepository repository) {
        this.repository = repository;
    }

    public ShortLink create(String originalUrl) {
        String code;

        do {
            code = UUID.randomUUID().toString().substring(0, 8);
        } while (repository.existsByCode(code));

        return repository.save(new ShortLink(code, originalUrl));
    }

    public Optional<ShortLink> findByCode(String code) {
        return repository.findByCode(code);
    }
}