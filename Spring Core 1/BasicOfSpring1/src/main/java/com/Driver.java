package com;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		BeanFactory bf = new ClassPathXmlApplicationContext("config.xml");
		// Person p=(Person)bf.getBean("myPerson"); else we don't type cast then we use like follow
		Person p=bf.getBean("myPerson",Person.class);
		Mobile m=bf.getBean("myMobile",Mobile.class);
		p.message();
		System.out.println(m.getNumber());
	}

}
