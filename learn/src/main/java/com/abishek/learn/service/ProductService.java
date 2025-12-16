package com.abishek.learn.service;

import java.util.List;

import com.abishek.learn.model.Product;

public interface ProductService {

    //CRUD
    Product createProduct (Product product);
    List<Product>getAllProduct();
    Product updateProductById(Long id,Product product);
    Product deleteProductById(Long id);


} 
