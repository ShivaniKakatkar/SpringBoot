package com.filtersDemo.filters;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.util.ContentCachingResponseWrapper;

import java.io.IOException;

//@Component
public class ResponseBodyFilter implements Filter {
    @Override
    public void doFilter(ServletRequest servletRequest,
                         ServletResponse servletResponse,
                         FilterChain filterChain)
            throws IOException, ServletException {
        HttpServletRequest httpServletRequest =
                (HttpServletRequest) servletRequest;

        HttpServletResponse httpServletResponse =
                (HttpServletResponse) servletResponse;

        ContentCachingResponseWrapper wrapperResponse =
                new ContentCachingResponseWrapper(httpServletResponse);

        filterChain.doFilter(servletRequest,wrapperResponse);

        byte[] originalBodyByte = wrapperResponse.getContentAsByteArray();
        String originalBody = new String(originalBodyByte);

        //"""  """ : formatting type to avoid formatting errors(using multiple +)
        String modified =
                """
                {
                    "OriginalResponse" : %s,
                    "AppName" : "Student Management System"
                }
                """.formatted(originalBody);
        wrapperResponse.resetBuffer();

        wrapperResponse.getWriter().write(modified);
        wrapperResponse.copyBodyToResponse();
    }
}
