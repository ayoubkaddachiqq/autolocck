package tn.esprit.autoloc.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class ExceptionHandlingAspect {

    @AfterThrowing(pointcut = "execution(* tn.esprit.autoloc.service..*(..))", throwing = "ex")
    public void logException(JoinPoint jp, Throwable ex) {
        log.error("[AOP-Exception] Méthode concernée : {}", jp.getSignature().toShortString());
        log.error("[AOP-Exception] Type de l'exception : {}", ex.getClass().getName());
        log.error("[AOP-Exception] Message d'erreur : {}", ex.getMessage());
    }
}