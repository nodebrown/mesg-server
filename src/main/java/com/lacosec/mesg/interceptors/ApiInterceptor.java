package com.lacosec.mesg.interceptors;

import com.google.cloud.firestore.Firestore;
import com.lacosec.mesg.models.AuthHolder;
import com.lacosec.mesg.services.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.HashMap;

@Component
public class ApiInterceptor implements HandlerInterceptor {

    @Autowired
    AuthService authService;

    @Override
    public boolean preHandle(HttpServletRequest req, HttpServletResponse resp, Object handler) throws Exception {
        resp.setStatus(HttpServletResponse.SC_FORBIDDEN);
        if(req.getRequestURI().startsWith("/auth")){
            resp.setStatus(HttpServletResponse.SC_OK);
            return true;
        }

        String token = req.getHeader("token");

        if(token == null){
            return false;
        }

        String publicKey = authService.getPublicKeyFromToken(token);

        if(publicKey == null){
            return false;
        }

        AuthHolder authHolder = new AuthHolder(publicKey);

        req.setAttribute("authHolder", authHolder);

        resp.setStatus(HttpServletResponse.SC_OK);

        return true;
    }
}
