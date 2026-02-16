package com.example.sunil.controller;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class AspectConfig {
	//pointcut
	@Before("execution(* com.example.sunil.controller..getMsg())")
	public void beforeMethod() { //Advice
		System.out.println("Before Rest controller method");
	}

}
