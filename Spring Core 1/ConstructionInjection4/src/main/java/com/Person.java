package com;

import java.util.List;

public class Person {

	private String name;
	private int age;
	
	private Mobile m;
	
	private List<String> app;
	
	 Person(String name) {
		super();
		this.name = name;
		
	}

	
	Person(String name, int age) {
		super();
		this.name = name;
		this.age = age;
	}
	

	 Person(String name, int age, Mobile m) {
		super();
		this.name = name;
		this.age = age;
		this.m = m;
	}


	 

	public Person(String name, int age, Mobile m, List<String> app) {
		super();
		this.name = name;
		this.age = age;
		this.m = m;
		this.app = app;
	}


	public String getName() {
		return name;
	}
	
	public int getAge() {
		return age;
	}


	public Mobile getM() {
		return m;
	}


	public List<String> getApp() {
		return app;
	}
	
}
