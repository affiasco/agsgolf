package com.fiasco.agsproducts.service;

import com.fiasco.agsproducts.entity.Product;

import java.util.List;
import java.util.Optional;

public interface ProductService {

    public Product saveOrUpdateProduct(Product product);

    public void deleteProductById(Long productId);

    public List<Product> findAllProducts();

    public Optional<Product> findProductById(Long id);
}
