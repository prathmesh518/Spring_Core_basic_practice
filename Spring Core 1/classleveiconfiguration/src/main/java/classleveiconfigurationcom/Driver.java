package classleveiconfigurationcom;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	      ApplicationContext ioc = new AnnotationConfigApplicationContext(DemoConfiguration.class);
	      Hospital h = ioc.getBean(Hospital.class);
	      System.out.println(h.getId());
	      System.out.println(h.getName());
	      
	}

}
