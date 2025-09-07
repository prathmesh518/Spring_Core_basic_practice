package classleveiconfigurationcom;

import org.springframework.stereotype.Component;

@Component
public class Hospital {

	private int id;
	private String name;
	
	Hospital(){
		System.out.println("hospital");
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
