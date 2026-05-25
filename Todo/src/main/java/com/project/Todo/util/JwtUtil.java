package com.project.Todo.util;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil
{
    private final String SECRET ="MohammedNoufalRizwanMMComputerScienceEngineerBackendProjectTodoApp";
    //app's password with that secret we create token(KEY FOR ENCRYPTION) generally given .env
    //if the attacker knows hw the token was generated then they will create the same
    private final long EXPIRATION=1000*30*60;
    //for JWT to accept it should be in Key format not in string
    //to create that key string of bytes is given
    private final Key secretKey = Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));

    public String generateToken(String email)
    {
       return  Jwts.builder()
                .setSubject(email)
                .setIssuedAt( new Date(System.currentTimeMillis()))
                .setExpiration( new Date(System.currentTimeMillis()+EXPIRATION))
                .signWith(secretKey, SignatureAlgorithm.HS256) //Digital Signature(Sealed Token) if opened == tampered
                .compact();
     }

     public String extractEmail(String token)
    {
        return Jwts.parserBuilder()
                //parserBuilder()  piruchu check panrathu to detect data changes
                .setSigningKey(secretKey)
                .build()
                .parseClaimsJws(token)
                //verifies whether the token is valid or not and return bidy and subj
                .getBody()
                .getSubject();
    }
    public boolean validateJwtToken(String token)
    {
        try
        {
                extractEmail(token);
                return true;
        }
        catch (JwtException e)
        {
            return false;
        }

    }

}
//whenever login/register a user create
// new JWT token generate
//in SecurityConfig add filter that only users having jwt token only access the API