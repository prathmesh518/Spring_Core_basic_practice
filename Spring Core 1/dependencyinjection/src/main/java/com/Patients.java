package com;

import javax.persistence.Entity;

import org.springframework.stereotype.Component;
@Entity
@Component
public class Patients {
	
	private int id;
	private String name;
	
	Patients(){
		System.out.println("Patients");
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
}
