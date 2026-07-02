package com.telstraacademy.portfolioalerts.filter;


import com.telstraacademy.portfolioalerts.service.RateLimiterService;
import io.github.bucket4j.Bucket;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class RateLimitFilter extends OncePerRequestFilter {

    private final RateLimiterService rateLimiterService;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                   HttpServletResponse response,
                                   FilterChain filterChain)
            throws ServletException, IOException {

        // ✅ Skip rate limit for internal or public endpoints (optional but recommended)
        String path = request.getRequestURI();
        if (path.startsWith("/auth") || path.startsWith("/actuator")) {
            filterChain.doFilter(request, response);
            return;
        }

        // ✅ 1. Identify client
        String clientIp = getClientIP(request);

        // ✅ 2. Get bucket
        Bucket bucket = rateLimiterService.resolveBucket(clientIp);

        // ✅ 3. Try consume token
        if (bucket.tryConsume(1)) {

            // ✅ Add rate headers
            response.setHeader("X-Rate-Limit-Remaining",
                    String.valueOf(bucket.getAvailableTokens()));

            filterChain.doFilter(request, response);

        } else {

            // ❌ Rate limit exceeded
            response.setStatus(HttpStatus.TOO_MANY_REQUESTS.value());
            response.setContentType("application/json");

            // ✅ Retry after hint (important for clients)
            response.setHeader("Retry-After", "60");

            response.getWriter().write("""
                    {
                      "error": "Too many requests",
                      "message": "Rate limit exceeded. Try again later."
                    }
                    """);
        }
    }

    /**
     * ✅ Extract real client IP safely
     */
    private String getClientIP(HttpServletRequest request) {

        String header = request.getHeader("X-Forwarded-For");

        if (header != null && !header.isBlank()) {
            return header.split(",")[0].trim();
        }

        return request.getRemoteAddr();
    }
}

