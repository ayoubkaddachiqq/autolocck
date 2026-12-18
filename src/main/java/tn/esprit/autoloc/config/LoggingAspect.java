package tn.esprit.autoloc.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Slf4j
@Aspect
@Component
public class LoggingAspect {

    @Before("execution(* tn.esprit.autoloc.service..*(..))")
    public void logAvant(JoinPoint jp) {
        log.info("[AOP-Before] Méthode appelée : {}.{}",
                jp.getSignature().getDeclaringType().getSimpleName(),
                jp.getSignature().getName());
        log.info("[AOP-Before] Paramètres : {}", Arrays.toString(jp.getArgs()));
    }

    @After("execution(* tn.esprit.autoloc.service..*(..))")
    public void logApres(JoinPoint jp) {
        log.info("[AOP-After] Fin d'exécution de la méthode : {}", jp.getSignature().getName());
    }
}