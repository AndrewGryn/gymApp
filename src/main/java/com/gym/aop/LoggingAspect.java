package com.gym.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {
    private static final Logger log = LoggerFactory.getLogger(LoggingAspect.class);

    @Around("execution(* com.gym.service..*(..)) || execution(* com.gym.facade..*(..))")
    public Object log(ProceedingJoinPoint pjp) throws Throwable {
        log.info("Entering {}", pjp.getSignature());
        try {
            Object result = pjp.proceed();
            log.info("Exiting {}", pjp.getSignature());
            return result;
        } catch (Throwable ex) {
            log.error("Exception in {}: {}", pjp.getSignature(), ex.getMessage());
            throw ex;
        }
    }
}
