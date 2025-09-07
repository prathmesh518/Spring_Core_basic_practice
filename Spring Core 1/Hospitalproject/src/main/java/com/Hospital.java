package com;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;


@Entity
public class Hospital {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	private String name;
	private String loc;
	@OneToMany
	private Branch b;
	@OneToMany
	private Patients p;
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
	public String getLoc() {
		return loc;
	}
	public void setLoc(String loc) {
		this.loc = loc;
	}
	public Branch getB() {
		return b;
	}
	public void setB(Branch b) {
		this.b = b;
	}
	public Patients getP() {
		return p;
	}
	public void setP(Patients p) {
		this.p = p;
	}
	@Override
	public String toString() {
		return "Hospital [id=" + id + ", name=" + name + ", loc=" + loc + ", b=" + b + ", p=" + p + "]";
	}
	
	
	
	
	
}
