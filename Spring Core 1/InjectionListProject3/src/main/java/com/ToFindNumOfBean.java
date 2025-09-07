package com;

import java.util.Arrays;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class ToFindNumOfBean {
// Qlist out all the beans exsiting in ioc container
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	    ApplicationContext ioc = new ClassPathXmlApplicationContext("config.xml");
	    String[] name = ioc.getBeanDefinitionNames();
	    Arrays.stream(name).forEach(System.out::println);
	}

}
