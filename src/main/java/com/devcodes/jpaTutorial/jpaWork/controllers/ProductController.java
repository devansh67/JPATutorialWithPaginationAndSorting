package com.devcodes.jpaTutorial.jpaWork.controllers;

import com.devcodes.jpaTutorial.jpaWork.entities.ProductEntity;
import com.devcodes.jpaTutorial.jpaWork.repositories.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
// Only for demo purpose otherwise no repository should be in the controller
@RestController
@RequestMapping(path = "/products")
public class ProductController {

    private final int PAGE_SIZE = 5;
    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping
    public List<ProductEntity> getAllProducts(
            @RequestParam(defaultValue = "") String title,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "0") Integer pageNumber) {

        return productRepository.findByTitleContainingIgnoreCase(
                title,
                PageRequest.of(pageNumber, PAGE_SIZE, Sort.by(sortBy, "price"))
        );

        // The url used to test the above changes is [http://localhost:8080/products?title=t&sortBy=price&pageNumber=0]

// return productRepository.findBy(Sort.by(Sort.Direction.DESC, sortBy, "price"));
// return productRepository.findBy(Sort.by(
//         Sort.Order.desc(sortBy),
//         Sort.Order.asc("title") // Used when same sortBy variables value for 2 objects
// ));
//
//        Pageable pageable = PageRequest.of(pageNumber, PAGE_SIZE, Sort.by(sortBy, "price"));
//
//        return productRepository.findAll(pageable).getContent();
    }
}
