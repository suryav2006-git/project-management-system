package com.surya.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class JwtConstant {

    public static String SECRET_KEY;

    @Value("${jwt.secret}")
    public void setSecretKey(String secret) {
        JwtConstant.SECRET_KEY = secret;
    }

    public static final String JWT_HEADER = "Authorization";

    
}
