package com;

import javax.persistence.Entity;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Entity
@Component
public class Hospital {

	private int id;
	private String name;
	@Autowired
	private  Patients p;
	
	
	public Patients getP() {
		return p;
	}
//	@Autowired we can use with variable as well as setp methods
	public void setP(Patients p) {
		this.p = p;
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
