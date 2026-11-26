package com.Controller;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

@Configuration
@ComponentScan("com.Controller")
@EnableWebMvc
public class MyConfing {

	@Bean
	public InternalResourceViewResolver getView() {
		InternalResourceViewResolver res = new InternalResourceViewResolver();
		res.setSuffix(".jsp");
		res.setPrefix("/WEB-INF/views/");
		return res;
	}
}
