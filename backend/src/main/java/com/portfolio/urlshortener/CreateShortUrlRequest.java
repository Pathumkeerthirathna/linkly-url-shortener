package com.portfolio.urlshortener;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Min;

public class CreateShortUrlRequest {
    @NotBlank
    @Pattern(regexp = "https?://.+", message = "URL must start with http:// or https://")
    private String url;
    @Min(value = 1, message = "Expiry must be at least 1 hour")
    private Integer expiresInHours;
    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }
    public Integer getExpiresInHours() { return expiresInHours; }
    public void setExpiresInHours(Integer expiresInHours) { this.expiresInHours = expiresInHours; }
}
