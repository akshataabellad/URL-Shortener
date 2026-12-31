package com.example.url_shortner;

import java.net.URI;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    private final ShortLinkService shortLinkService;

    public HomeController(ShortLinkService shortLinkService) {
        this.shortLinkService = shortLinkService;
    }

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @PostMapping("/shorten")
    public String shorten(
            @RequestParam String originalUrl,
            Model model) {

        try {
            URI destination = URI.create(originalUrl.trim());
            String scheme = destination.getScheme();

            if (destination.getHost() == null
                    || scheme == null
                    || !(scheme.equalsIgnoreCase("http")
                         || scheme.equalsIgnoreCase("https"))) {
                model.addAttribute(
                        "error",
                        "Enter a complete web address beginning with http:// or https://."
                );
                return "index";
            }

            ShortLink link =
                    shortLinkService.create(destination.toString());

            model.addAttribute(
                    "shortUrl",
                    "http://localhost:8081/r/" + link.getCode()
            );

            return "index";

        } catch (IllegalArgumentException exception) {
            model.addAttribute("error", "That URL is not valid.");
            return "index";
        }
    }

    @GetMapping("/r/{code}")
    public ResponseEntity<Void> redirect(
            @PathVariable String code) {

        Optional<ShortLink> link =
                shortLinkService.findByCode(code);

        if (link.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity
                .status(HttpStatus.FOUND)
                .location(URI.create(link.get().getOriginalUrl()))
                .build();
    }
}