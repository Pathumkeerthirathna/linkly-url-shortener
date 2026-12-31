package com.portfolio.urlshortener;

import java.time.LocalDateTime;

public class ShortUrlResponse {
    private final String originalUrl, shortCode, shortUrl;
    private final LocalDateTime createdAt, expiresAt;
    private final long clickCount;
    public ShortUrlResponse(ShortUrl entity, String shortUrl) {
        this.originalUrl = entity.getOriginalUrl(); this.shortCode = entity.getShortCode();
        this.shortUrl = shortUrl; this.createdAt = entity.getCreatedAt();
        this.expiresAt = entity.getExpiresAt(); this.clickCount = entity.getClickCount();
    }
    public String getOriginalUrl() { return originalUrl; }
    public String getShortCode() { return shortCode; }
    public String getShortUrl() { return shortUrl; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getExpiresAt() { return expiresAt; }
    public long getClickCount() { return clickCount; }
}
