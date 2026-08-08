package com.codingshuttle.jpaTutorial.jpa;

import com.codingshuttle.jpaTutorial.jpa.entities.ProductEntity;
import com.codingshuttle.jpaTutorial.jpa.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class JpaApplicationTests {


	@Autowired
	private ProductRepository productRepository;

	@Test
	void contextLoads() {
	}

	@Test
	void testRepository() {
		ProductEntity productEntity =  ProductEntity.builder()
				.name("I phone 17")
				.price(50000)
				.quantity(2)
				.category("Electronic")
				.brand("Apple")
				.build();
		ProductEntity saveProductEntity = productRepository.save(productEntity);
		System.out.println(saveProductEntity);

	}

}
