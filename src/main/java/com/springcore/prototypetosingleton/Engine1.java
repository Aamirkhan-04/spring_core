package com.springcore.prototypetosingleton;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class Engine1 {
	public Engine1() {
		System.out.println("Engine1 Object Created");
	}
	public void start() {
		System.out.println("Engine1 Started");
	}
}
