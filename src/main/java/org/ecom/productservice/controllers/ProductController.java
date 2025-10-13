package org.ecom.productservice.controllers;

import lombok.Getter;
import org.ecom.productservice.models.Product;
import org.ecom.productservice.services.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController

@RequestMapping("/products")
public class ProductController {

    private ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    //http://localhost:8080/products/1 --> get single product with id = 1
    @GetMapping("/{id}")
    public Product getSingleProduct(@PathVariable("id") Long productId) {
        return productService.getSingleProduct(productId);
    }

    //http://localhost:8080/products --> get all products
    @GetMapping
    public List<Product> getAllProduct(){
        return productService.getAllProduct();

       // ResponseEntity<Product> responseEntity = new ResponseEntity<>(new Product(), null, null);

    }

    @PostMapping
    public Product createProduct() {
        return new Product();
    }

    @DeleteMapping
    public void deteteProduct(@PathVariable("id") Long productId) {

    }
    @PatchMapping("/{id}") //partial udate
    public void udpateProduct(@PathVariable("id") Long productId, @RequestBody Product product) {

    }

    @PutMapping("/{id}")
    public void replaceProduct(@PathVariable("id") Long productId, @RequestBody Product product) {

    }
}
