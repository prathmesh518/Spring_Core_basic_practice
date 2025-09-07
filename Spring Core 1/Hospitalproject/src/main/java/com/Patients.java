package com;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToOne;

@Entity
public class Patients {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int pid;
	private String pname;
	private int page;
	private String pgender;
	private String treatement;
	@OneToOne
	private Branch pb;
	public int getPid() {
		return pid;
	}
	public void setPid(int pid) {
		this.pid = pid;
	}
	public String getPname() {
		return pname;
	}
	public void setPname(String pname) {
		this.pname = pname;
	}
	public int getPage() {
		return page;
	}
	public void setPage(int page) {
		this.page = page;
	}
	public String getPgender() {
		return pgender;
	}
	public void setPgender(String pgender) {
		this.pgender = pgender;
	}
	public String getTreatement() {
		return treatement;
	}
	public void setTreatement(String treatement) {
		this.treatement = treatement;
	}
	public Branch getPb() {
		return pb;
	}
	public void setPb(Branch pb) {
		this.pb = pb;
	}
	
	@Override
	public String toString() {
		return "Patients [pid=" + pid + ", pname=" + pname + ", page=" + page + ", pgender=" + pgender + ", treatement="
				+ treatement + ", pb=" + pb + "]";
	}
	
	
	
	
}
