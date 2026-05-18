package com.vetcare.vetcare.security;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;
import java.io.IOException;

@Component
public class JwtAuthenticationiEntryPoint implements AuthenticationEntryPoint {
    @Override
    public void commence(HttpServletRequest req, HttpServletResponse resp, org.springframework.security.core.AuthenticationException e) throws IOException{
        resp.sendError(HttpServletResponse.SC_UNAUTHORIZED,"Accceso no autorizado");
    }
}
