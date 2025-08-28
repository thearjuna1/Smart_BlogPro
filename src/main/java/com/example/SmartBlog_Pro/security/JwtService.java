package com.example.SmartBlog_Pro.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;
import java.util.function.Function;

@Service
public class JwtService {

    private final String SECRET = "this_is_mus!!@31nfwbsiee345fhbvhjcsaoknkfDBWURB_384rrvjbdehq"; // at least 32 chars
    private final String REFRESH_SECRET = "THIS_IS-HIVY-fbfsnswqc3EHW248()3*%$32FOR-REFRESHTOKEN";  // at least 32 chars
    private final Long EXP = 1000L * 60 * 15; // 15 min

    // === Keys ===
    private Key getAccessSignKey() {
        return Keys.hmacShaKeyFor(SECRET.getBytes());
    }

    private Key getRefreshSignKey() {
        return Keys.hmacShaKeyFor(REFRESH_SECRET.getBytes());
    }

    // === Generate Tokens ===
    public String generateAccessToken(String username) {
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXP))
                .signWith(getAccessSignKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    public String generateRefreshToken(String username) {
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000L * 60 * 60 * 24 * 7)) // 7 days
                .signWith(getRefreshSignKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    // === Extract Claims ===
    private <T> T extractClaims(String token, Key key, Function<Claims, T> claimsResolver) {
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
        return claimsResolver.apply(claims);
    }

    // === Extract Username ===
    public String extractUsernameFromAccessToken(String token) {
        return extractClaims(token, getAccessSignKey(), Claims::getSubject);
    }

    public String extractUsernameFromRefreshToken(String token) {
        return extractClaims(token, getRefreshSignKey(), Claims::getSubject);
    }

    // === Validate Tokens ===
    public boolean validateAccessToken(String token, UserDetails userDetails) {
        final String username = extractUsernameFromAccessToken(token);
        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token, getAccessSignKey()));
    }
    public boolean validateRefreshToken(String token , UserDetails userDetails){
        final String username = extractUsernameFromRefreshToken(token);
        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token , getRefreshSignKey()));
    }

    //    public boolean validateRefreshToken(String token, UserDetails userDetails) {
//        final String username = extractUsernameFromRefreshToken(token);
//        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token, getRefreshSignKey()));
//    }
   // public boolean validateRefreshToken(String token) {
//        try {
//            Jwts.parserBuilder()
//                    .setSigningKey(getRefreshSignKey())
//                    .build()
//                    .parseClaimsJws(token);
//            return true;
//        } catch (Exception e) {
//            return false;
//        }
//    }
//    public boolean validateRefreshToken(String token) {
//        try {
//            if (token.startsWith("Bearer ")) {
//                token = token.substring(7);
//            }
//            Jwts.parserBuilder()
//                    .setSigningKey(getRefreshSignKey())
//                    .build()
//                    .parseClaimsJws(token);
//            return true;
//        } catch (io.jsonwebtoken.ExpiredJwtException e) {
//            System.out.println("Refresh token expired!");
//            return false;
//        } catch (Exception e) {
//            System.out.println("Invalid refresh token: " + e.getMessage());
//            return false;
//        }
//    }


    boolean isTokenExpired (String token, Key key){
            Date expiration = extractClaims(token, key, Claims::getExpiration);
            return expiration.before(new Date());
        }
    }

