package co.edu.elecciones.commons.security;
import org.springframework.boot.context.properties.ConfigurationProperties;
@ConfigurationProperties(prefix="app.jwt")
public record JwtProperties(String secret, long expirationMinutes) { public long expirationMinutes(){return expirationMinutes==0?480:expirationMinutes;} }
