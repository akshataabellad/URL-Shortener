package com.example.url_shortner;

import java.net.URI;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RestController
@RequestMapping("/api/links")
public class ShortLinkRestController {

    private final ShortLinkService service;

    public ShortLinkRestController(ShortLinkService service) {
        this.service = service;
    }

    public record CreateRequest(String originalUrl) {}

    public record LinkResponse(
            String code,
            String originalUrl,
            String shortUrl,
            long clicks) {}

    @PostMapping
    public ResponseEntity<LinkResponse> create(
            @RequestBody CreateRequest request) {

        try {
            URI url = URI.create(request.originalUrl().trim());

            if (url.getHost() == null ||
                    !("http".equalsIgnoreCase(url.getScheme()) ||
                      "https".equalsIgnoreCase(url.getScheme())) ||
                    url.getUserInfo() != null ||
                    url.toString().length() > 2048) {
                throw new IllegalArgumentException();
            }

            ShortLink link = service.create(url.toString());

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(toResponse(link));

        } catch (IllegalArgumentException | NullPointerException e) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Invalid URL");
        }
    }

    @GetMapping("/{code}")
    public LinkResponse get(@PathVariable String code) {
        ShortLink link = service.findByCode(code)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Link not found"));

        return toResponse(link);
    }

    private LinkResponse toResponse(ShortLink link) {
        String baseUrl = ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .build()
                .toUriString();

        return new LinkResponse(
                link.getCode(),
                link.getOriginalUrl(),
                baseUrl + "/r/" + link.getCode(),
                link.getClicks());
    }
}