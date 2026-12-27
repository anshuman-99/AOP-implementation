package com.redis.FAQApplication.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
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
    @After("execution(* com.redis.FAQApplication.FAQController.getFaqById(..))")
    public void logBeforeMethod(JoinPoint joinPoint){
        logger.info("Before method execution...{}..",joinPoint.getSignature().getName());
    }
}
