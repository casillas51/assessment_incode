package com.incode.assessment.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import lombok.extern.slf4j.Slf4j;

import org.jspecify.annotations.NonNull;
import org.slf4j.MDC;

import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.UUID;

@Slf4j
@Component
public class VerificationIdFilter extends OncePerRequestFilter {

    public static final String MDC_KEY = "verificationId";

    public static final String HEADER_NAME = "X-Verification-Id";

    @Override
    protected void doFilterInternal(HttpServletRequest request,
            @NonNull HttpServletResponse response,
            @NonNull FilterChain filterChain
    ) throws ServletException, IOException {

        String verificationId = request.getParameter(MDC_KEY);

        if (verificationId == null || verificationId.isBlank()) {
            verificationId = UUID.randomUUID().toString();
        }

        MDC.put(MDC_KEY, verificationId);
        response.setHeader(HEADER_NAME, verificationId);

        try {
            log.debug(
                    "Incoming request [{} {}] verificationId=[{}]",
                    request.getMethod(),
                    request.getRequestURI(),
                    verificationId
            );

            filterChain.doFilter(
                    request,
                    response
            );

        } finally {
            MDC.clear();
        }
    }

}