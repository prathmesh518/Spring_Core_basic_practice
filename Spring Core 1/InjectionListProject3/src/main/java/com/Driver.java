package com;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		BeanFactory	bf=new ClassPathXmlApplicationContext("config.xml");
		Mobile m=bf.getBean("myMobile",Mobile.class);
	
		System.out.println(m.getNumber());
		System.out.println(m.getApp());
	}

//	write the program to 
//	list out all the beans exsiting in ioc container
}
