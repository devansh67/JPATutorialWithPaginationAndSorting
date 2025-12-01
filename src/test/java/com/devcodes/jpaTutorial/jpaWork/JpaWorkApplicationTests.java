package com.devcodes.jpaTutorial.jpaWork;

import com.devcodes.jpaTutorial.jpaWork.entities.ProductEntity;
import com.devcodes.jpaTutorial.jpaWork.repositories.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@SpringBootTest
class JpaWorkApplicationTests {

	@Autowired
	ProductRepository productRepository;

	@Test
	void contextLoads() {
	}

	@Test
	void testRepository() {
		ProductEntity productEntity = ProductEntity.builder()
				.sku("nestle234")
				.title("Nestle Chocolate")
				.price(BigDecimal.valueOf(123.45))
				.quantity(12)
				.build();

		ProductEntity savedProductEntity = productRepository.save(productEntity);
		System.out.println(savedProductEntity);
	}

	@Test
	void getRepository() {
//		List<ProductEntity> entities = productRepository.findByCreatedAtAfter(LocalDateTime.of(2024,1,1,0,0,0));
//		System.out.println(entities);

//		List<ProductEntity> productEntities = productRepository.findByQuantityGreaterThanAndPriceLessThan(11, 125);
//		System.out.println(productEntities);

//		List<ProductEntity> entities = productRepository.findByTitleLike("%Choco%");
//		System.out.println(entities);

//		List<ProductEntity> entities = productRepository.findByTitleContaining("Choco");
//		System.out.println(entities);

//		List<ProductEntity> entities = productRepository.findByTitleContainingIgnoreCase("CHOCO");
//		System.out.println(entities);
	}

	@Test
	void getSingleFromRepository() {
//		Optional<ProductEntity> productEntity = productRepository.findByTitleContainingAndPriceGreaterThan("Pepsi",10);
//		productEntity.ifPresent(System.out::println);

		Optional<ProductEntity> productEntity = productRepository.findByTitleAndPrice("Pepsi",14.4);
		productEntity.ifPresent(System.out::println);
	}
}
