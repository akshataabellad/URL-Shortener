package com.example.url_shortner;

import java.net.URI;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@Controller
public class HomeController {
    private final ShortLinkService shortLinkService;

    public HomeController(ShortLinkService shortLinkService) {
        this.shortLinkService = shortLinkService;
    }

    private void preparePage(Model model) {
        model.addAttribute("links", shortLinkService.recentLinks());
        model.addAttribute("baseUrl", ServletUriComponentsBuilder.fromCurrentContextPath().build().toUriString());
    }

    @GetMapping("/")
    public String home(Model model) {
        preparePage(model);
        return "index";
    }

    @PostMapping("/shorten")
    public String shorten(@RequestParam(defaultValue = "") String originalUrl,
                          @RequestParam(required = false) String alias, Model model) {
        preparePage(model);
        model.addAttribute("inputUrl", originalUrl);
        model.addAttribute("alias", alias);
        try {
            URI destination = URI.create(originalUrl.trim());
            String scheme = destination.getScheme();
            if (destination.getHost() == null || scheme == null ||
                    !(scheme.equalsIgnoreCase("http") || scheme.equalsIgnoreCase("https")) ||
                    destination.getUserInfo() != null || destination.toString().length() > 2048) {
                throw new IllegalArgumentException("Enter a complete HTTP or HTTPS URL without credentials (maximum 2048 characters).");
            }
            ShortLink link = shortLinkService.create(destination.toString(), alias);
            model.addAttribute("shortUrl", model.getAttribute("baseUrl") + "/r/" + link.getCode());
            model.addAttribute("targetUrl", link.getOriginalUrl());
            preparePage(model);
        } catch (DataIntegrityViolationException exception) {
            model.addAttribute("error", "That alias is already in use. Please try again.");
        } catch (IllegalArgumentException exception) {
            model.addAttribute("error", exception.getMessage() == null ? "That URL is invalid." : exception.getMessage());
        }
        return "index";
    }

    @GetMapping("/r/{code}")
    public ResponseEntity<Void> redirect(@PathVariable String code) {
        return shortLinkService.visit(code)
                .map(link -> ResponseEntity.status(HttpStatus.FOUND)
                        .location(URI.create(link.getOriginalUrl())).<Void>build())
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
