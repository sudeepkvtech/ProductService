package org.ecom.productservice.services;

import org.ecom.productservice.models.Product;

import java.util.List;

public interface ProductService {

    Product getSingleProduct(Long productId);

    List<Product> getAllProduct();

    Product createProduct(Product product);

    void deteteProduct(Long productId);

    void udpateProduct(Long productId, Product product);

    void replaceProduct(Long productId, Product product);
}
