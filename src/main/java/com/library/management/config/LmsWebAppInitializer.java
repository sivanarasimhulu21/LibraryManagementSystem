package com.library.management.config;

import org.springframework.web.WebApplicationInitializer;
import org.springframework.web.context.ContextLoaderListener;
import org.springframework.web.context.support.XmlWebApplicationContext;
import org.springframework.web.filter.CharacterEncodingFilter;
import org.springframework.web.filter.HiddenHttpMethodFilter;
import org.springframework.web.servlet.DispatcherServlet;

import javax.servlet.FilterRegistration;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.ServletRegistration;
import java.util.EnumSet;

import static javax.servlet.DispatcherType.REQUEST;

/**
 * Programmatic replacement for {@code web.xml}, targeting the Servlet 3.0+ API
 * exposed by Tomcat 9 (equivalent of PetclinicInitializer in the original PetClinic domain).
 */
public class LmsWebAppInitializer implements WebApplicationInitializer {

    @Override
    public void onStartup(ServletContext servletContext) throws ServletException {

        // Root Spring application context (services, repositories, persistence)
        XmlWebApplicationContext rootContext = new XmlWebApplicationContext();
        rootContext.setConfigLocation("classpath:spring/business-config.xml");
        servletContext.addListener(new ContextLoaderListener(rootContext));

        // Dispatcher servlet application context (web layer)
        XmlWebApplicationContext servletAppContext = new XmlWebApplicationContext();
        servletAppContext.setConfigLocations(
                "classpath:spring/mvc-core-config.xml",
                "classpath:spring/mvc-view-config.xml");

        ServletRegistration.Dynamic dispatcher =
                servletContext.addServlet("dispatcher", new DispatcherServlet(servletAppContext));
        dispatcher.setLoadOnStartup(1);
        dispatcher.addMapping("/");
        dispatcher.setMultipartConfig(new javax.servlet.MultipartConfigElement("", 5242880, 5242880, 0));

        FilterRegistration.Dynamic encodingFilter =
                servletContext.addFilter("characterEncodingFilter", new CharacterEncodingFilter("UTF-8", true));
        encodingFilter.addMappingForUrlPatterns(EnumSet.of(REQUEST), true, "/*");

        FilterRegistration.Dynamic hiddenMethodFilter =
                servletContext.addFilter("hiddenHttpMethodFilter", new HiddenHttpMethodFilter());
        hiddenMethodFilter.addMappingForUrlPatterns(EnumSet.of(REQUEST), true, "/*");
    }
}
