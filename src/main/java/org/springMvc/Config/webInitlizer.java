package org.springMvc.Config;

import org.springframework.web.WebApplicationInitializer;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRegistration;

public class webInitlizer implements WebApplicationInitializer {

	@Override
	public void onStartup(ServletContext servletContext) throws ServletException {
		
	AnnotationConfigWebApplicationContext cn=new AnnotationConfigWebApplicationContext();
	cn.register(WebConfig.class);
	
	DispatcherServlet ds=new DispatcherServlet(cn);
	ServletRegistration.Dynamic reg=servletContext.addServlet("dispatcher",ds);
	 reg.setLoadOnStartup(1);
     reg.addMapping("/");

	}

}
