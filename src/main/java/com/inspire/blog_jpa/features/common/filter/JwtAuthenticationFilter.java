package com.inspire.blog_jpa.features.common.filter;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.Key;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter{
    @Value("${jwt.secret}") // .yml 에 등록된 키값을 사용할 수 있음.
    private String secret;
    
    private Key key;

    @PostConstruct
    private void init(){
        System.out.println("debug >>> Provider jwt secret : "+secret);
        this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, 
                                    HttpServletResponse response, 
                                    FilterChain filterChain) throws ServletException, IOException {
        System.out.println("debug >>> JwtAuthenticationFilter doFilterInternal");

        String endpoint = request.getRequestURI();
        System.out.println("debug >>> JwtFilter user request path(endPoint) : "+endpoint);
        String method = request.getMethod();
        System.out.println("debug >>> JwtFilter user request method : "+method);

        // preflight options 로 전달이 이루어질때만 동작
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())){
            System.out.println("debug >>> JwtAuthenticationFilter preflight OPTIONS");

            // 환경정보를 configuration 통해서 전달
            filterChain.doFilter(request, response);

            return;
        }

        String header = request.getHeader("Authorization");
        System.out.println("debug >>> JwtAuthenticationFilter header : "+header);
        if(header ==null || !header.startsWith("Bearer ")){
            System.out.println("debug >>> JwtAuthenticationFilter Not Authorization");
            filterChain.doFilter(request, response);
            return;
        }
        String token = header.substring(7);
        System.out.println("debug >>> JwtAuthenticationFilter token : "+token);

        try{
            Claims claims = Jwts.parserBuilder()
                        .setSigningKey(key)
                        .build()
                        .parseClaimsJws(token)
                        .getBody();

            String email = claims.getSubject();
            System.out.println("debug >>> JwtAuthenticationFilter claims get email : "+email);

            // JwtProvider 의해서 Role 이 입력된 경우 사용가능
            String role = claims.get(("role"), String.class);
            System.out.println("debug >>> JwtAuthenticationFilter claims get role : "+role);

            // security 인증정보를 담는객체 (Principal, credential, authorities)
            // UsernamePasswordAuthenticationToken
            // SecurityContextHolder <- user primary key (email)

            UsernamePasswordAuthenticationToken authenticationToken =
                new UsernamePasswordAuthenticationToken(
                    email,
                    null,
                    role != null ?
                    java.util.List.of(() -> "ROLE_"+role) :
                    java.util.List.of());

            // 요청한 사용자와 인증정보객체 연동
            authenticationToken
                .setDetails(new WebAuthenticationDetailsSource()
                                .buildDetails(request));

            SecurityContextHolder.getContext().setAuthentication(authenticationToken);
            System.out.println("debug >>> JwtAuthenticationFilter context holder set");
            filterChain.doFilter(request, response);
        }catch(Exception e){
            e.printStackTrace();
        }

    }
    
}
