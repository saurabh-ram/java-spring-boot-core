package com.saurabh.spring.springaop.aspects;

import java.util.Arrays;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ComprehensiveLoggingAspect {

	@Around("execution(* com.saurabh.spring.springaop.ProductServiceImpl.multiply(..))")
	public Object logExecutionDetails(ProceedingJoinPoint joinPoint) throws Throwable {
		// Log method name and arguments
		String methodName = joinPoint.getSignature().getName();
		Object[] args = joinPoint.getArgs();
		System.out.println("Executing method: " + methodName);
		System.out.println("Arguments: " + Arrays.toString(args));

		// Start measuring time
		long start = System.currentTimeMillis();

		// Proceed with method execution
		Object result = joinPoint.proceed();

		// Target Object
		System.out.println(joinPoint.getTarget().getClass().getSimpleName());
		// Proxy Object
		System.out.println(joinPoint.getThis().getClass().getSimpleName());
		// Calculate execution time
		long elapsedTime = System.currentTimeMillis() - start;
		System.out.println("Method " + methodName + " executed in " + elapsedTime + " ms");

		return result;
	}
}
