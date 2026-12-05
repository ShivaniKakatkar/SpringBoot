# Interceptors in Spring Boot

## Introduction

Interceptors in Spring Boot are used to intercept HTTP requests before they reach the controller and after the controller processes them. They are part of the Spring MVC framework.

## Why Use Interceptors?

- Request logging.
- Authentication and authorization.
- Checking user access.
- Measuring request processing time.
- Performing common operations before and after controller execution.

## How Interceptors Work

```text
Client
  |
  v
DispatcherServlet
  |
  v
Interceptor (preHandle)
  |
  v
Controller
  |
  v
Interceptor (postHandle)
  |
  v
View Rendering
  |
  v
Interceptor (afterCompletion)
  |
  v
Client
```

## Important Interceptor Methods

1. `preHandle()` - Executes before the controller method.
2. `postHandle()` - Executes after the controller method but before view rendering.
3. `afterCompletion()` - Executes after the complete request processing.

## Creating an Interceptor

- Implement the `HandlerInterceptor` interface.
- Override the required methods.
- Register the interceptor using `WebMvcConfigurer`.

## Filters vs Interceptors

| Filters                          | Interceptors                     |
|----------------------------------|----------------------------------|
| Part of Servlet API              | Part of Spring MVC               |
| Execute before DispatcherServlet | Execute within DispatcherServlet |
| Implement `Filter`               | Implement `HandlerInterceptor`   |

## Conclusion

Interceptors help manage common request-processing tasks without adding repetitive code to controllers. They are useful for logging, authentication, authorization, and monitoring request execution time.