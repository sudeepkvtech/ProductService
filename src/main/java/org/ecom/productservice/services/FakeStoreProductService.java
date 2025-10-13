package org.ecom.productservice.services;

import org.ecom.productservice.dtos.FakeStoreProductDto;
import org.ecom.productservice.models.Category;
import org.ecom.productservice.models.Product;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service
public class FakeStoreProductService implements ProductService {

    public RestTemplate restTemplate;

    public FakeStoreProductService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }
    @Override
    public Product getSingleProduct(Long productId) {

        FakeStoreProductDto fakeStoreProductDto =
                restTemplate.getForObject("https://fakestoreapi.com/products/"+ productId,
                FakeStoreProductDto.class);
        
        return convertFakeStoreProductDtoToProduct(fakeStoreProductDto);


    }


    @Override
    public List<Product> getAllProduct() {

        FakeStoreProductDto[]
                fakeStoreProductDtos = restTemplate.getForObject("https://fakestoreapi.com/products",
                FakeStoreProductDto[].class);

        List<Product> products = new ArrayList<>();

        for (FakeStoreProductDto fakeStoreProductDto : fakeStoreProductDtos) {
            products.add(convertFakeStoreProductDtoToProduct(fakeStoreProductDto));
        }
        return products;
    }

    @Override
    public Product createProduct(Product product) {
        return null;
    }

    @Override
    public void deteteProduct(Long productId) {

    }

    @Override
    public void udpateProduct(Long productId, Product product) {

    }

    @Override
    public void replaceProduct(Long productId, Product product) {

    }

    //Mapping
    private Product convertFakeStoreProductDtoToProduct(FakeStoreProductDto fakeStoreProductDto) {
        Product product = new Product();
        product.setCategory(new Category());
        product.setTitle(fakeStoreProductDto.getTitle());
        product.setPrice(fakeStoreProductDto.getPrice());
        product.setDescription(fakeStoreProductDto.getDescription());
        product.setImage(fakeStoreProductDto.getImage());
        product.setId(fakeStoreProductDto.getId());
        product.getCategory().setValue(fakeStoreProductDto.getCategory()); //Just setting a value for category class
        return product;
    }
}


//Note here that we are not using Product entity class because we are using FakeStoreProductDto
//because we are retrieving data from fakestore API and our product class might not match the fakestore API
//data. So we use FakeStoreProductDto and then transform this DTO our entity class