package BankappSprintBootJWT.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

    @Pointcut("execution(* BankappSprintBootJWT.service..*(..))")
    public void serviceMethods() {
    }

    @Pointcut("execution(* BankappSprintBootJWT.controller..*(..))")
    public void controllerMethods() {
    }

    @Around("serviceMethods() || controllerMethods()")
    public Object logMethodExecution(ProceedingJoinPoint joinPoint) throws Throwable {
        String methodName = joinPoint.getSignature().getDeclaringTypeName()
                + "." + joinPoint.getSignature().getName();
        logger.info("[AOP] Entering {} with args: {}", methodName, Arrays.toString(joinPoint.getArgs()));

        long start = System.currentTimeMillis();
        try {
            Object result = joinPoint.proceed();
            long duration = System.currentTimeMillis() - start;
            logger.info("[AOP] Exiting {} -> result: {}, took {} ms", methodName, result, duration);
            return result;
        } catch (Throwable t) {
            long duration = System.currentTimeMillis() - start;
            logger.error("[AOP] {} threw {} after {} ms: {}", methodName, t.getClass().getSimpleName(), duration, t.getMessage());
            throw t;
        }
    }

    @AfterThrowing(pointcut = "serviceMethods()", throwing = "ex")
    public void logServiceException(Exception ex) {
        logger.warn("[AOP] Service layer exception: {} - {}", ex.getClass().getSimpleName(), ex.getMessage());
    }
}
