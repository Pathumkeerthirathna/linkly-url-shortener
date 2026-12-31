package com.portfolio.urlshortener;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "short_urls", uniqueConstraints = @UniqueConstraint(name = "uk_short_code", columnNames = "short_code"),
       indexes = @Index(name = "idx_short_code", columnList = "short_code"))
public class ShortUrl {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "original_url", nullable = false, length = 2048)
    private String originalUrl;
    @Column(name = "short_code", nullable = false, length = 12, unique = true)
    private String shortCode;
    @Column(nullable = false)
    private LocalDateTime createdAt;
    private LocalDateTime expiresAt;
    @Column(nullable = false)
    private long clickCount = 0;

    protected ShortUrl() {}
    public ShortUrl(String originalUrl, String shortCode, LocalDateTime expiresAt) {
        this.originalUrl = originalUrl; this.shortCode = shortCode;
        this.createdAt = LocalDateTime.now(); this.expiresAt = expiresAt;
    }
    public Long getId() { return id; }
    public String getOriginalUrl() { return originalUrl; }
    public String getShortCode() { return shortCode; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getExpiresAt() { return expiresAt; }
    public long getClickCount() { return clickCount; }
    public void incrementClickCount() { clickCount++; }
    public boolean isExpired() { return expiresAt != null && LocalDateTime.now().isAfter(expiresAt); }
}
