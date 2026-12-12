package org.microservice.userservice.Filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.event.Level;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

/**
 * Logs one structured line per HTTP request.
 * 2xx/3xx -> INFO, 4xx -> WARN, 5xx -> ERROR.
 */
@Slf4j
@Component
public class LogFilter extends OncePerRequestFilter {

    private static final int CLIENT_ERROR_MIN_STATUS = 400;
    private static final int SERVER_ERROR_MIN_STATUS = 500;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        long start = System.currentTimeMillis();
        try {
            filterChain.doFilter(request, response);
        } finally {
            long durationMs = System.currentTimeMillis() - start;
            int status = response.getStatus();
            log.atLevel(levelFor(status))
                    .addKeyValue("httpMethod", request.getMethod())
                    .addKeyValue("path", request.getRequestURI())
                    .addKeyValue("status", status)
                    .addKeyValue("durationMs", durationMs)
                    .log("{} {} -> {} in {} ms", request.getMethod(), request.getRequestURI(), status, durationMs);
        }
    }

    private static Level levelFor(int status) {
        if (status >= SERVER_ERROR_MIN_STATUS) {
            return Level.ERROR;
        }
        if (status >= CLIENT_ERROR_MIN_STATUS) {
            return Level.WARN;
        }
        return Level.INFO;
    }
}
