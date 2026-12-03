package com.filtersDemo.filters;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;

import java.io.IOException;

public class DummyFilter implements Filter {
    @Override
    public void doFilter(ServletRequest servletRequest,
                         ServletResponse servletResponse,
                         FilterChain filterChain)
            throws IOException, ServletException {

        HttpServletRequest httpServletRequest = (HttpServletRequest) servletRequest;

        String uri = httpServletRequest.getRequestURI();

        if (!uri.equals("/api/")){
            filterChain.doFilter(servletRequest,servletResponse);
        }
        System.out.println("Dummy Filter Called");

        filterChain.doFilter(servletRequest,servletResponse);
    }
}
