package org.microservice.userservice.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    @Around("execution(* org.microservice.userservice.Service..*(..))")
    public Object logExecution(ProceedingJoinPoint joinPoint) throws Throwable {

        String method = joinPoint.getSignature().toShortString();

        System.out.println("-> " + method + " çağrıldı");

        long start = System.currentTimeMillis();

        try {
            return joinPoint.proceed();
        }
        finally {
            long finish = System.currentTimeMillis() - start;
            System.out.println("<- " + method + " tamamlandi (" + finish + " ms)");
        }
    }
}