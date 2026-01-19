package com.yispl.statement;

import org.apache.catalina.servlets.WebdavServlet;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class StatementApplication {

	public static void main(String[] args) {
		
		SpringApplication.run(StatementApplication.class, args);
	}
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@Bean
	public ServletRegistrationBean h2servletRegistration() {
		ServletRegistrationBean registration = new ServletRegistrationBean(new WebdavServlet());
		registration.addUrlMappings("/h2-console/*");
		return registration;
	}
}
