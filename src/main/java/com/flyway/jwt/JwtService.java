package com.flyway.jwt;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

@Component
public class JwtService {
	
	public static final String SECRET_KEY="BRVkfKsz/HzfqYMJtVTQuVE+kH2epu9Eu9KN/SMY4Y8=";
	
	
	public String generateToken(UserDetails userDetails) {
		Map<String, Object> claimsData = new HashMap<>();
		claimsData.put("role", "CİO");

        return Jwts.builder()
                .setSubject(userDetails.getUsername())
                .addClaims(claimsData)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis()+1000*60*60*2))
                .signWith(getKey(), SignatureAlgorithm.HS256)
                .compact();
	}

    public Object getClaimsByKey(String token,String key){
        Claims claims = getClaims(token);
        return claims.get(key);
    }


    public Claims getClaims(String token){
        return Jwts.parserBuilder()
                .setSigningKey(getKey())
                .build().parseClaimsJws(token).getBody();
    }

    public <T> T exportToken(String token, Function<Claims,T> claimsFunction){
        Claims claims = getClaims(token);
        return claimsFunction.apply(claims);
    }

    public boolean isTokenExpired(String token){
        Date expireDate = exportToken(token,Claims::getExpiration);
        return !(new Date().before(expireDate));
    }
    
    public String getUserNameByToken(String token) {
    	return exportToken(token, Claims::getSubject);
    }


    public Key getKey(){
        byte[] keyBytes = Decoders.BASE64.decode(SECRET_KEY);
        return Keys.hmacShaKeyFor(keyBytes);
    }




}
