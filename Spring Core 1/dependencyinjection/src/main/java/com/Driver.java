package com;

import javax.persistence.EntityManager;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 ApplicationContext ioc = new AnnotationConfigApplicationContext(DemoConfiguration.class);
	      Hospital h = ioc.getBean(Hospital.class);
//	      System.out.println(h.getId());
//	      System.out.println(h.getName());
	      System.out.println(h.getP());
//	      
//	     EntityManager em = ioc.getBean(EntityManager.class);
//	    System.out.println();
	     
//	     difference between @Bean And @Component
//	    Explie Spring
//	    explin ioc
//	    dependency injection
//	    @Autowired
//	    ioc container
//	    beanfactory and Application context
//	    Module of spring
	    
	}

}
