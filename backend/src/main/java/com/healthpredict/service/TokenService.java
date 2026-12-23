package com.healthpredict.service;
import com.healthpredict.entity.User;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
@Service
public class TokenService {
  private final SecretKey key;
  public TokenService(@Value("${app.jwt-secret}") String s) { key = Keys.hmacShaKeyFor(s.getBytes(StandardCharsets.UTF_8)); }
  public String create(User u) {
    return Jwts.builder().subject(u.id.toString()).claim("role", u.role)
      .expiration(new Date(System.currentTimeMillis() + 86_400_000)).signWith(key).compact();
  }
  public Claims read(String t) { return Jwts.parser().verifyWith(key).build().parseSignedClaims(t).getPayload(); }
}
