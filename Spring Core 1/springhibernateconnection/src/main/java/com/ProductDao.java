package com;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.Query;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ProductDao {

	@Autowired
	EntityManager em;
	
	public void saveProduct(Product p) {
		EntityTransaction et = em.getTransaction();
		et.begin();
		em.persist(p);
		et.commit();
	}
	
	public void printDetails() {
		EntityTransaction et = em.getTransaction();
		et.begin();
		String jpql ="select p from Product p";
		Query query = em.createQuery(jpql);
		List li = query.getResultList();
		System.out.println(li);
		et.commit();
	}
      
	public String findId(int i) {
		EntityTransaction et = em.getTransaction();
		 Product p = em.find(Product.class, i );
		 return p.getName();
	}
	
	public void deleteId(int i) {
		EntityTransaction et = em.getTransaction();
		Product p = em.find(Product.class, i);
		em.remove(p);
		
		
		}
}
