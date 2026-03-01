package com.saurabh.spring.springorm.product.test;

import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.saurabh.spring.springorm.product.dao.ProductDao;
import com.saurabh.spring.springorm.product.entity.Product;

public class Test {

	public static ApplicationContext context;
	
	public static void main(String[] args) {
		context = new ClassPathXmlApplicationContext("com/saurabh/spring/springorm/product/test/productconfig.xml");
		ProductDao productDao = (ProductDao) context.getBean("productDaoImplBean");
//		Product product = new Product();
//		product.setId(3);
//		product.setName("Mac Book");
//		product.setDesc("Apple Laptop");
//		product.setPrice(70000);
//		productDao.create(product);
//		product.setId(3);
//		product.setName("Mac Book");
//		product.setDesc("Apple Laptop");
//		product.setPrice(80000);
//		productDao.update(product);
//		productDao.delete(product);
		Product product = productDao.find(3);
		System.out.println("Product with ID " + 3 + " : " + product);
		List<Product> products = productDao.findAll();
		System.out.println("Products: " + products);
	}
}
