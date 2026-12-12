package org.microservice.taskservice.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

/**
 * Measures service-layer method duration. Normal calls are logged at DEBUG,
 * calls slower than {@link #SLOW_CALL_THRESHOLD_MS} at WARN.
 * Exceptions are logged centrally by GlobalExceptionHandler.
 */
@Slf4j
@Aspect
@Component
public class LoggingAspect {

    private static final long SLOW_CALL_THRESHOLD_MS = 500;

    @Around("execution(* org.microservice.taskservice.Service..*(..))")
    public Object logExecution(ProceedingJoinPoint joinPoint) throws Throwable {
        String method = joinPoint.getSignature().toShortString();
        long start = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long durationMs = System.currentTimeMillis() - start;
        if (durationMs > SLOW_CALL_THRESHOLD_MS) {
            log.atWarn()
                    .addKeyValue("method", method)
                    .addKeyValue("durationMs", durationMs)
                    .addKeyValue("thresholdMs", SLOW_CALL_THRESHOLD_MS)
                    .log("Slow service call: {} took {} ms", method, durationMs);
        } else {
            log.atDebug()
                    .addKeyValue("method", method)
                    .addKeyValue("durationMs", durationMs)
                    .log("Service call {} completed in {} ms", method, durationMs);
        }
        return result;
    }
}
