package com.portfolio.urlshortener;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import javax.validation.Valid;
import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/api/urls")
public class ShortUrlController {
    private final ShortUrlService service;
    public ShortUrlController(ShortUrlService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<ShortUrlResponse> create(@Valid @RequestBody CreateShortUrlRequest request,
                                                   @RequestHeader(value = "Host", required = false) String host) {
        ShortUrl created = service.create(request.getUrl(), request.getExpiresInHours());
        String base = "http://localhost:8080";
        return ResponseEntity.status(HttpStatus.CREATED).body(new ShortUrlResponse(created, base + "/" + created.getShortCode()));
    }
    @GetMapping
    public List<ShortUrlResponse> list() {
        return service.findAll().stream()
            .map(item -> new ShortUrlResponse(item, "http://localhost:8080/" + item.getShortCode()))
            .collect(Collectors.toList());
    }
    @GetMapping("/{code}/stats")
    public ShortUrlResponse stats(@PathVariable String code) {
        ShortUrl item = service.findAll().stream().filter(x -> x.getShortCode().equals(code)).findFirst()
            .orElseThrow(() -> new ResourceNotFoundException("Short link was not found."));
        return new ShortUrlResponse(item, "http://localhost:8080/" + item.getShortCode());
    }
    @GetMapping("/{code}")
    public ResponseEntity<Void> redirect(@PathVariable String code) {
        ShortUrl item = service.resolve(code);
        return ResponseEntity.status(HttpStatus.FOUND).location(URI.create(item.getOriginalUrl())).build();
    }
}
