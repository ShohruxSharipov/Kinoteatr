package org.example.exception;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletResponse;
import javassist.NotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.NoHandlerFoundException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.io.IOException;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UnauthorisedException.class)
    public void handleUnauthorized(UnauthorisedException unauthorisedException, HttpServletResponse response) throws IOException {
        response.sendRedirect("/login");
    }

    @ExceptionHandler({NoHandlerFoundException.class, NoResourceFoundException.class})
    public String handleNoEndpoint(ServletException ex,
                                 HttpServletResponse response,
                                 Model model) {
        response.setStatus(HttpStatus.NOT_FOUND.value());
        model.addAttribute("message", ex.getMessage());
        model.addAttribute("path", null);
        return "404";
    }

    @ExceptionHandler({MovieNotFoundException.class, TicketNotFoundException.class})
    public String handleNotFound(RuntimeException ex,
                                 HttpServletResponse response,
                                 Model model) {
        response.setStatus(HttpStatus.NOT_FOUND.value());
        model.addAttribute("message", ex.getMessage());
        model.addAttribute("path", null);
        return "404";
    }

    @ExceptionHandler(Exception.class)
    public String handleException(Exception exception, Model model) {
        model.addAttribute("message", exception.getMessage());
        return "Error";
    }
}
