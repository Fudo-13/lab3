package ru.bsuedu.cad.lab;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ParseTimeAspect {

    @Around(
            "execution(* ru.bsuedu.cad.lab.CSVParser.parse(..))"
    )
    public Object measureTime(
            ProceedingJoinPoint joinPoint
    ) throws Throwable {

        long start = System.nanoTime();

        Object result = joinPoint.proceed();

        long end = System.nanoTime();

        System.out.println(
                "CSV parsing time: "
                        + (end - start) / 1_000_000.0
                        + " ms"
        );

        return result;
    }
}