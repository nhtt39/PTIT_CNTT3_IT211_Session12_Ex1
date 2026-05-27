package btvn.it211_ss12_ex1;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    @Pointcut("execution(* btvn.it211_ss12_ex1.*Controller.*(..))")
    public void controllerMethods() {
    }

    @Pointcut("execution(* btvn.it211_ss12_ex1.*Service.*(..))")
    public void serviceMethods() {
    }

    @Before("controllerMethods()")
    public void logBeforeControllerMethod(JoinPoint joinPoint) {
        System.out.println("========== AOP BEFORE ==========");
        System.out.println("Method controller duoc goi: " + joinPoint.getSignature().getName());
        System.out.println("Tham so dau vao: " + Arrays.toString(joinPoint.getArgs()));
    }

    @AfterReturning(pointcut = "serviceMethods()", returning = "result")
    public void logAfterReturningServiceMethod(JoinPoint joinPoint, Object result) {
        System.out.println("========== AOP AFTER RETURNING ==========");
        System.out.println("Method service: " + joinPoint.getSignature().getName());
        System.out.println("Ket qua tra ve: " + result);
    }

    @Around("controllerMethods()")
    public Object logControllerExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();

        try {
            return joinPoint.proceed();
        } finally {
            long endTime = System.currentTimeMillis();
            long duration = endTime - startTime;

            System.out.println("========== AOP AROUND ==========");
            System.out.println("Method controller: " + joinPoint.getSignature().getName());
            System.out.println("Thoi gian thuc thi: " + duration + " ms");
        }
    }
}