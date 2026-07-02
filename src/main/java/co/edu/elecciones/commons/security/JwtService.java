package co.edu.elecciones.commons.security;
import io.jsonwebtoken.*; import io.jsonwebtoken.security.Keys; import java.nio.charset.StandardCharsets; import java.security.Key; import java.time.Instant; import java.util.*; import org.springframework.security.core.GrantedAuthority; import org.springframework.security.core.userdetails.UserDetails;
public class JwtService {
  private final JwtProperties properties; public JwtService(JwtProperties properties){this.properties=properties;}
  private Key key(){ String s=properties.secret(); if(s==null || s.length()<32) s="change-this-secret-with-at-least-32-characters"; return Keys.hmacShaKeyFor(s.getBytes(StandardCharsets.UTF_8)); }
  public String generate(UserDetails user){ Map<String,Object> claims=new HashMap<>(); claims.put("roles", user.getAuthorities().stream().map(GrantedAuthority::getAuthority).toList()); Instant now=Instant.now(); return Jwts.builder().claims(claims).subject(user.getUsername()).issuedAt(Date.from(now)).expiration(Date.from(now.plusSeconds(properties.expirationMinutes()*60))).signWith(key()).compact(); }
  public String username(String token){ return Jwts.parser().verifyWith((javax.crypto.SecretKey)key()).build().parseSignedClaims(token).getPayload().getSubject(); }
  public boolean valid(String token, UserDetails user){ try { return username(token).equals(user.getUsername()); } catch(Exception e){ return false; } }
}
