package com.sesson12.security.jwt;

import io.jsonwebtoken.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component

public class JWTProvider {
    private static final Logger log = LoggerFactory.getLogger(JWTProvider.class);
    @Value("${jwt.expiration}")
    private long expiration;

    @Value("${jwt.secret}")
    private String secret;

    public String generationToken(String username){
        Date now = new Date(new  Date().getTime() +  expiration);
        return Jwts.builder()
                .setIssuedAt(now)
                .setSubject(username)
                .signWith(SignatureAlgorithm.HS256, secret)
                .compact();
    }

    public boolean validateToken(String token){
        try{
            Jwts.parser().setSigningKey(secret).parseClaimsJws(token);
            return true;
        } catch (ExpiredJwtException e){
            log.error(e.getMessage());
        } catch (UnsupportedJwtException e){
            log.error(e.getMessage());
        } catch (IllegalArgumentException e){
            log.error(e.getMessage());
        } catch (MalformedJwtException e){
            log.error(e.getMessage());
        } catch (SignatureException e){
            log.error(e.getMessage());
        }

        return false;
    }

    public String getUsernameFromToken(String token){
        return Jwts.parser().setSigningKey(secret).parseClaimsJws(token).getBody().getSubject();
    }
}
