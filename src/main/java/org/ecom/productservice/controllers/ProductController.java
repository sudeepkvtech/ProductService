package org.ecom.productservice.controllers;

import lombok.Getter;
import org.ecom.productservice.models.Product;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController

@RequestMapping("/products")
public class ProductController {

    //http://localhost:8080/products/1 --> get single product with id = 1
    @GetMapping("/{id}")
    public Product getSingleProduct(@PathVariable("id") Long productId) {
        return new Product();
    }

    //http://localhost:8080/products --> get all products
    @GetMapping
    public List<Product> getAllProduct(){
        return new ArrayList<>();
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
