package com.interceptordemo.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

@Component
public class LoggingInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler)
            throws Exception {

        System.out.println("Incoming Request---------");
        System.out.println("Http Method: "+ request.getMethod());
        System.out.println("Request URI: "+ request.getRequestURI());
        System.out.println("Request Parameter: "+ request.getQueryString());
        System.out.println("Client IP: "+ request.getRemoteAddr());
        System.out.println("Token Header: "+request.getHeader("token"));

        if (handler instanceof HandlerMethod handlerMethod){
            System.out.println("Controller name: "+ handlerMethod.getBeanType().getName());
            System.out.println("Method name: "+handlerMethod.getMethod().getName());
        }

        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request,
                                HttpServletResponse response,
                                Object handler,
                                Exception ex)
            throws Exception {
        System.out.println("Response Status:"+ response.getStatus());
    }

}
