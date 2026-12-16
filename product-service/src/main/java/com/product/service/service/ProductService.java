package com.product.service.service;

import com.ms.entities.product.ProductDetailsDTO;
import com.ms.entities.product.ProductRepository;
import com.product.service.dto.ProductDTO;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;
import java.util.Collections;
import java.util.List;

@Service
public class ProductService {

    private static final Logger logger = LogManager.getLogger(ProductService.class);
    ProductRepository productRepository;

    ProductService(ProductRepository productRepository){
        this.productRepository = productRepository;
    }


    @CircuitBreaker(name = "productService", fallbackMethod = "fallback")
    @Retry(name = "productService", fallbackMethod = "fallback")
    @RateLimiter(
            name = "productService",
            fallbackMethod = "fallback")
    public List<ProductDetailsDTO> getProducts(){
        logger.info ("Fetching all products from the database");
        try{
            return productRepository.findAllProductDetails ().stream ().toList ();
        } catch (Exception e) {
            throw new RuntimeException("Products service is down");
        }
    }

    public List<ProductDTO> fallback(Exception ex) {
        return Collections.emptyList();
    }
}
