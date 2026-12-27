package org.example.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.example.exception.UnauthorisedException;
import org.springframework.web.servlet.HandlerInterceptor;

public class AdminInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        if (request.getRequestURI().contains("admin")) {
            HttpSession session = request.getSession();
            Object isAdmin = session.getAttribute("isAdmin");
            if (isAdmin != null && (Boolean) isAdmin) {
                return true;
            }
            throw new UnauthorisedException("401");
        }
        return true;
    }
}
