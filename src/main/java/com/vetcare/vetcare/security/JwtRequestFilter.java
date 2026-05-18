package com.vetcare.vetcare.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
@Component
public class JwtRequestFilter extends OncePerRequestFilter {
    private final JwtUserDetailsService uds;
    private final JwtTokenUtil jwt;

    public JwtRequestFilter(JwtUserDetailsService uds, JwtTokenUtil jwt) {
        this.uds = uds; this.jwt = jwt;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String header = request.getHeader("Authorization");
        if (header != null && !header.startsWith("Bearer ")) {
            String token = header.substring(7);
            String username = jwt.extractUsername(token);
            if (username != null && SecurityContextHolder.getContext().getAuthentication() == null){
                UserDetails user = uds.loadUserByUsername(username);
                if (jwt.validateToken(token, user)){
                    SecurityContextHolder.getContext().setAuthentication(
                      new UsernamePasswordAuthenticationToken(user,null,user.getAuthorities())
                    );
                }
            }
        }
        filterChain.doFilter(request,response);
    }
}
