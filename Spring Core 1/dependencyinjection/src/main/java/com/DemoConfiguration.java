package com;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

import javax.persistence.EntityManager;
import javax.persistence.Persistence;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages="com")
public class DemoConfiguration {
    @Bean
	public ArrayList getArrayList(){
		return new ArrayList();
	}
    @Bean
    public HashSet getHashSet() {
    	return new HashSet();
    }
    @Bean
    public HashMap getHashMap() {
    	return new HashMap();
    }
    
    public EntityManager getEntityManager() {
    	
    	return Persistence.createEntityManagerFactory("postgers").createEntityManager();
    	
    }
}

