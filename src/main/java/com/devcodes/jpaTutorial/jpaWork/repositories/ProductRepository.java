package com.devcodes.jpaTutorial.jpaWork.repositories;

import com.devcodes.jpaTutorial.jpaWork.entities.ProductEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<ProductEntity, Long> {
    // Custom method
    List<ProductEntity> findBy(Sort sort);

    Page<ProductEntity> findAll(Pageable page);

    List<ProductEntity> findByTitle(String title);

    List<ProductEntity> findByCreatedAtAfter(LocalDateTime after);

    List<ProductEntity> findByQuantityAndPrice(int i, double v);

    List<ProductEntity> findByQuantityGreaterThanAndPriceLessThan(int i, int i1);

    List<ProductEntity> findByTitleLike(String s);

    List<ProductEntity> findByTitleContaining(String choco);

    List<ProductEntity> findByTitleContainingIgnoreCase(String s, Pageable pageable);

    Optional<ProductEntity> findByTitleContainingAndPriceGreaterThan(String name, int price);

    @Query("select e from ProductEntity e where e.title=:title and e.price=:price")
    Optional<ProductEntity> findByTitleAndPrice(String title, double price);

    List<ProductEntity> findByTitleOrderByPrice(String name);

    List<ProductEntity> findByOrderByPrice();
}
