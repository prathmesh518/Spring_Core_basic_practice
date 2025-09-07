package com;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

public class HospitalAdd {

	public static void addDetails(String hname,String hloc,String bname,int bpin,String pname,int age,String gender,String tret) {
		EntityManager em = CreateConnection.getEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Hospital h=new Hospital();
		h.setName(hname);
		h.setLoc(hloc);
		
		Branch b=new Branch();
		b.setBname(bname);
		b.setPin(bpin);
		
		Patients p=new Patients();
		p.setPname(pname);
		p.setPage(age);
		p.setPgender(gender);
		p.setTreatement(tret);
		
		p.setPb(b);
		b.setBp(p);
		b.setH(h);
		h.setB(b);
		h.setP(p);
		
		et.begin();
		em.persist(h);
		em.persist(b);
		em.persist(p);
		et.commit();
	}
}
