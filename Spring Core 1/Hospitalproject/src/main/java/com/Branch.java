package com;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;

@Entity
public class Branch {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int bid;
	private String bname;
	private int pin;
	@OneToOne
	private Hospital h;
	@OneToMany
	private Patients bp;
	public int getBid() {
		return bid;
	}
	public void setBid(int bid) {
		this.bid = bid;
	}
	public String getBname() {
		return bname;
	}
	public void setBname(String bname) {
		this.bname = bname;
	}
	public int getPin() {
		return pin;
	}
	public void setPin(int pin) {
		this.pin = pin;
	}
	public Hospital getH() {
		return h;
	}
	public void setH(Hospital h) {
		this.h = h;
	}
	public Patients getBp() {
		return bp;
	}
	public void setBp(Patients bp) {
		this.bp = bp;
	}
	
	
	
}
