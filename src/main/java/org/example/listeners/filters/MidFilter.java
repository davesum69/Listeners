package org.example.listeners.filters;

import jakarta.servlet.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class MidFilter implements jakarta.servlet.Filter {
    @Override
    public void init(FilterConfig filterConfig) {
        // initialization logic if needed
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest httpRequest = (HttpServletRequest) servletRequest;

        // 1. Logic BEFORE the controller runs
        System.out.println("FILTER: Received request on URI: " + httpRequest.getRequestURI());

        // 2. Pass the request down the chain to the next filter or controller
        chain.doFilter(servletRequest, servletResponse);

        // 3. Logic AFTER the controller finishes
        System.out.println("FILTER: Response sent back to client.");
    }

    @Override
    public void destroy() {
        // cleanup logic if needed
    }
}
