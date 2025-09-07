package com;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		BeanFactory	bf=new ClassPathXmlApplicationContext("config.xml");
		Person p=bf.getBean("myPerson",Person.class);
		Mobile m=bf.getBean("myMobile",Mobile.class);
		System.out.println(p.getName());
		System.out.println(p.getAge());
		System.out.println(p.getM());
		System.out.println(p.getApp());
		
	}
	
}


