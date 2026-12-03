# Filters in Spring Boot

## Introduction

Filters in Spring Boot are used to intercept incoming HTTP requests and outgoing responses. They execute before a request reaches the controller and after the response is generated.

## Why Use Filters?

- Request and response logging.
- Authentication and authorization.
- Request validation.
- Adding or modifying response headers.
- Measuring request processing time.

## How Filters Work

```text
Client
  |
  v
Filter
  |
  v
DispatcherServlet
  |
  v
Controller
  |
  v
Response
  |
  v
Filter
  |
  v
Client
```

## Important Filter Methods

1. `init()` - Initializes the filter.
2. `doFilter()` - Processes incoming requests and outgoing responses.
3. `destroy()` - Releases resources when the filter is destroyed.

## Creating a Filter

- Implement the `Filter` interface.
- Override its methods.
- Register the filter using `@Component` or `FilterRegistrationBean`.

## Important Concept

filter`Chain.doFilter(servletRvequest, servletResponse)` passes the request to the next filter or servlet for further processing.

## Filters vs Interceptors

| Filters                          | Interceptors                   |
|----------------------------------| ------------------------------ |
| Part of Servlet API              | Part of Spring MVC             |
| Execute before DispatcherServlet | Execute within Spring MVC      |
| Implement `Filter`               | Implement `HandlerInterceptor` |

## Conclusion

Filters help handle common tasks such as logging, authentication, and request validation without writing the same logic in multiple controllers.
