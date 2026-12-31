package com.example.url_shortner;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

@DataJpaTest
class ShortLinkRepositoryTests {

    @Autowired
    private ShortLinkRepository repository;

    @Test
    void savesAndFindsLinkByCode() {
        repository.save(
                new ShortLink("test1234", "https://example.com")
        );

        var result = repository.findByCode("test1234");

        assertTrue(result.isPresent());
        assertEquals(
                "https://example.com",
                result.get().getOriginalUrl()
        );
    }
}