package com;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {

	public static void main(String[] args) {
	BeanFactory	bf=new ClassPathXmlApplicationContext("config.xml");
	Mobile m=bf.getBean("myMobile",Mobile.class);
	Person p=bf.getBean("myPerson",Person.class);
	System.out.println(p.getName());
	System.out.println(p.getM());
	}
}
