package com.building.security.jwt;

import com.building.entity.UserEntity;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Component
@RequiredArgsConstructor
public class JwtTokenUtil {

  @Value("${jwt.access.expiration}")
  private int accessTokenExpiration;

  @Value("${jwt.access.secretKey}")
  private String accessTokenSecretKey;


  private Key getAccessSignInKey() {
    byte[] bytes = Decoders.BASE64.decode(accessTokenSecretKey);
    return Keys.hmacShaKeyFor(bytes);
  }

  public String generateAccessToken(UserEntity user) {
    Map<String, Object> claims = new HashMap<>();

    claims.put("email", user.getEmail());

    claims.put("roles", user.getUserRoles().stream()
      .map(role -> role.getRole().getCode())
      .toList());

    claims.put("authorities", user.getUserRoles().stream()
      .flatMap(role -> role.getRole().getPermissions().stream())
      .map(permission -> permission.getCode())
      .distinct()
      .toList());

    return Jwts.builder()
      .setClaims(claims)
      .setSubject(user.getEmail())
      .setIssuedAt(new Date())
      .setExpiration(new Date(System.currentTimeMillis() + accessTokenExpiration * 1000L))
      .signWith(getAccessSignInKey(), SignatureAlgorithm.HS256)
      .compact();
  }

  private Claims extractAllClaims(String token) {
    return Jwts.parserBuilder()
      .setSigningKey(getAccessSignInKey())
      .build()
      .parseClaimsJws(token)
      .getBody();
  }

  public <T> T extractClaim(String token, Function<Claims, T> resolver) {
    Claims claims = extractAllClaims(token);
    return resolver.apply(claims);
  }

  public String extractEmail(String token) {
    return extractClaim(token, Claims::getSubject);
  }

  public boolean isTokenExpired(String token) {
    Date expirationDate = extractClaim(token, Claims::getExpiration);
    return expirationDate.before(new Date());
  }

  public boolean validateToken(String token, UserDetails userDetails) {
    String email = extractEmail(token);
    return email.equals(userDetails.getUsername()) && !isTokenExpired(token);
  }
}
