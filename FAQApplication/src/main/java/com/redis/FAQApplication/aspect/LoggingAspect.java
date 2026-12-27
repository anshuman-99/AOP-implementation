package com.redis.FAQApplication.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;

import org.slf4j.Logger;

@Aspect
@Configuration
public class LoggingAspect {

    private Logger logger= LoggerFactory.getLogger(LoggingAspect.class);

    //@Before("execution(* com.redis.FAQApplication.FAQController.getFaqById(..))")
    //@Before("execution(* com.redis.FAQApplication.FAQController.*(..))")
    //@Before("execution(* com.redis.FAQApplication.*.*(..))")
    //@After("execution(* com.redis.FAQApplication.FAQController.getFaqById(..))")
    @Around("execution(* com.redis.FAQApplication.FAQController.getFaqById(..))")
    public Object logBeforeMethod(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        logger.info("Before method execution...{}..",proceedingJoinPoint.getSignature().getName());
        Object result=proceedingJoinPoint.proceed();
        logger.info("After method execution...{}..",proceedingJoinPoint.getSignature().getName());
        return result;

    }
}
