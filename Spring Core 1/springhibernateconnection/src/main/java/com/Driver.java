package com;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;



public class Driver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 ApplicationContext ioc = new AnnotationConfigApplicationContext(DemoConfiguration.class);
		 Product p = ioc.getBean(Product.class);
//		 p.setName("oneplus");
//		 p.setPrice(45000);
		 
		 ProductDao dao = ioc.getBean(ProductDao.class);
//		 dao.saveProduct(p);
//		 System.out.println(dao.findId(2));    
		 dao.deleteId(2);
		 dao.printDetails();
	}

}
