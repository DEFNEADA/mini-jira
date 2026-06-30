package org.microservice.taskservice.Filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Slf4j
@Component
public class logFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        log.info("filter çalıştı");
        log.info(request.getMethod() + " " + request.getHeaderNames().toString());

        long start = System.currentTimeMillis();

        filterChain.doFilter(request, response);

        long finish = System.currentTimeMillis() - start;

        log.info("Sistem" + finish + "ms sürdü.");

    }
}
