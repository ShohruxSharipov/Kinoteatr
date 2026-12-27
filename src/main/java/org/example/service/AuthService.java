package org.example.service;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final HttpSession session;

    public AuthService(HttpSession session) {
        this.session = session;
    }

    public boolean validate(String login, String password) {
        return login.equals("admin") && password.equals("admin123");
    }
}
