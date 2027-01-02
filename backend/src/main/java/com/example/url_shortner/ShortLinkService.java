package com.example.url_shortner;

import java.util.Optional;
import java.util.UUID;
import java.util.List;
import org.springframework.transaction.annotation.Transactional;

import org.springframework.stereotype.Service;

@Service
public class ShortLinkService {

    private final ShortLinkRepository repository;

    public ShortLinkService(ShortLinkRepository repository) {
        this.repository = repository;
    }

    public ShortLink create(String originalUrl) {
        return create(originalUrl, null);
    }

    public ShortLink create(String originalUrl, String alias) {
        if (alias != null && !alias.isBlank()) {
            String code = alias.trim();
            if (!code.matches("[A-Za-z0-9_-]{3,8}")) {
                throw new IllegalArgumentException("Alias must contain 3–8 letters, numbers, hyphens or underscores.");
            }
            if (repository.existsByCode(code)) {
                throw new IllegalArgumentException("That alias is already in use.");
            }
            return repository.saveAndFlush(new ShortLink(code, originalUrl));
        }
        String code;

        do {
            code = UUID.randomUUID().toString().substring(0, 8);
        } while (repository.existsByCode(code));

        return repository.save(new ShortLink(code, originalUrl));
    }

    public Optional<ShortLink> findByCode(String code) {
        return repository.findByCode(code);
    }

    public List<ShortLink> recentLinks() {
        return repository.findTop50ByOrderByIdDesc();
    }

    @Transactional
    public Optional<ShortLink> visit(String code) {
        repository.incrementClicks(code);
        return repository.findByCode(code);
    }
}
