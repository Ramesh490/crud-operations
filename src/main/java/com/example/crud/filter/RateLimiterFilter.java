package com.example.crud.filter;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.example.crud.dto.RequestInfo;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class RateLimiterFilter extends OncePerRequestFilter {

    private final Map<String, RequestInfo> requestMap = new ConcurrentHashMap<>();

    private static final int MAX_REQUESTS = 5;
    private static final long TIME_WINDOW = 60_000; // 1 minute

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        if (request.getRequestURI().equals("/users")) {

            String ip = request.getRemoteAddr();

            RequestInfo info = requestMap.computeIfAbsent(ip,
                    k -> new RequestInfo(0, System.currentTimeMillis()));

            synchronized (info) {

                long now = System.currentTimeMillis();

               
                if (now - info.getStartTime() > TIME_WINDOW) {
                    info.setCount(0);
                    info.setStartTime(now);
                }

                if (info.getCount() >= MAX_REQUESTS) {
                    response.setStatus(HttpStatus.TOO_MANY_REQUESTS.value());
                    response.getWriter().write("Rate limit exceeded");
                    return;
                }

                info.increment();
            }
        }

        filterChain.doFilter(request, response);
    }

	
}
