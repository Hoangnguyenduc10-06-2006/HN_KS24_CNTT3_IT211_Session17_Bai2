package com.re.session17;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import javax.crypto.SecretKey;
import java.util.Date;

@SpringBootApplication
public class Session17Bai1Application {

    public static void main(String[] args) {

        SecretKey key = Keys.hmacShaKeyFor(
                "mySecretKeymySecretKeymySecretKey123456"
                        .getBytes()
        );

        String token = Jwts.builder()
                .subject("Hưng đẹp trai")
                .issuedAt(new Date())
                .expiration(
                        new Date(System.currentTimeMillis() + 3600000)
                )
                .signWith(key)
                .compact();

        System.out.println(token);

        SpringApplication.run(Session17Bai1Application.class, args);
    }

}
