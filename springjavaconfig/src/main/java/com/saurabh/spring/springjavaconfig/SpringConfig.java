package com.saurabh.spring.springjavaconfig;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Scope;

@Configuration
@Import(DaoConfig.class)
public class SpringConfig {

	@Bean(initMethod = "init", destroyMethod = "destroy")
	@Scope(scopeName = "prototype")
	public Service service() {
		return new Service();
	}

}
