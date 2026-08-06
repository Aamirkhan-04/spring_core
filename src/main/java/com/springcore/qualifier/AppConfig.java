package com.springcore.qualifier;

import org.springframework.context.annotation.ComponentScan; 
import org.springframework.stereotype.Component;

@Component
@ComponentScan(basePackages = "com.springcore.qualifier")
public class AppConfig {

}
