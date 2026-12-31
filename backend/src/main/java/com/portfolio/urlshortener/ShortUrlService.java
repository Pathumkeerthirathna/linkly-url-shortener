package com.portfolio.urlshortener;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class ShortUrlService {
    private static final String ALPHABET = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private final ShortUrlRepository repository;
    public ShortUrlService(ShortUrlRepository repository) { this.repository = repository; }

    @Transactional
    public ShortUrl create(String url, Integer expiresInHours) {
        LocalDateTime expiry = expiresInHours == null ? null : LocalDateTime.now().plusHours(expiresInHours);
        for (int attempt = 0; attempt < 5; attempt++) {
            String code = generateCode();
            if (repository.existsByShortCode(code)) continue;
            try { return repository.saveAndFlush(new ShortUrl(url.trim(), code, expiry)); }
            catch (DataIntegrityViolationException collision) {
                if (attempt == 4) throw new IllegalStateException("Could not allocate a unique short code. Please try again.");
            }
        }
        throw new IllegalStateException("Could not allocate a unique short code. Please try again.");
    }
    @Transactional(readOnly = true)
    public List<ShortUrl> findAll() { return repository.findAll(); }
    @Transactional
    public ShortUrl resolve(String code) {
        ShortUrl item = repository.findByShortCode(code)
            .orElseThrow(() -> new ResourceNotFoundException("Short link was not found."));
        if (item.isExpired()) throw new ResourceNotFoundException("This short link has expired.");
        item.incrementClickCount();
        return item;
    }
    private String generateCode() {
        StringBuilder result = new StringBuilder(7);
        for (int i = 0; i < 7; i++) result.append(ALPHABET.charAt(ThreadLocalRandom.current().nextInt(ALPHABET.length())));
        return result.toString();
    }
}
