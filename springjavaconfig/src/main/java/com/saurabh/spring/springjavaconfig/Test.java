package com.saurabh.spring.springjavaconfig;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Test {

//	private static AnnotationConfigApplicationContext context;

	public static void main(String[] args) {

//		It can be used for one Java Configuration class only
//		ApplicationContext context = new AnnotationConfigApplicationContext(SpringConfig.class);

//		It can be used for multiple Java Configuration classes via register() method available in AnnotationConfigApplicationContext.		
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(SpringConfig.class);

//		context = new AnnotationConfigApplicationContext(SpringConfig.class);
//		context = new AnnotationConfigApplicationContext();
//		context.register(SpringConfig.class);

//		Dao dao = context.getBean(Dao.class);
//		dao.create();

		Service service = context.getBean(Service.class);
		int hashCode = service.hashCode();
		service.save();
		System.out.println("hashCode: " + hashCode);

		Service serviceX = context.getBean(Service.class);
		int hashCodeX = serviceX.hashCode();
		System.out.println("hashCodeX: " + hashCodeX);

		context.close();
	}

}
