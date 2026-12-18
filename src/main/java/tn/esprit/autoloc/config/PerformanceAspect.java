package tn.esprit.autoloc.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class PerformanceAspect {

    @Around("execution(* tn.esprit.autoloc.service..*(..))")
    public Object mesurerTemps(ProceedingJoinPoint pjp) throws Throwable {
        long debut = System.currentTimeMillis();
        try {
            return pjp.proceed();                      // exécute la vraie méthode
        } finally {
            long duree = System.currentTimeMillis() - debut;
            String methode = pjp.getSignature().toShortString();
            log.info("[AOP-Performance] {} exécutée en {} ms", methode, duree);
            if (duree > 1000) {
                log.warn("[AOP-Performance] ATTENTION : méthode lente {} ({} ms > 1000 ms)", methode, duree);
            }
        }
    }
}