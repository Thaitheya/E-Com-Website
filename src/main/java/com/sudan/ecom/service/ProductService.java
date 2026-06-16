package com.sudan.ecom.service;

import com.sudan.ecom.model.Products;
import com.sudan.ecom.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    @Autowired
    private ProductRepo repo;

    public List<Products> getAllProducts() {
        return repo.findAll();

    }

    public Products getProductById(int id) {
        return repo.findById(id).orElse(new Products());
    }

    public Products addProduct(Products products, MultipartFile imageFile) throws IOException {

        products.setImageName(imageFile.getOriginalFilename());
        products.setImageType(imageFile.getContentType());
        products.setImageData(imageFile.getBytes());

        return repo.save(products);
    }

    public Products updateProduct(int id, Products products, MultipartFile imageFile) throws IOException {
        products.setImageData(imageFile.getBytes());
        products.setImageName(imageFile.getOriginalFilename());
        products.setImageType(imageFile.getContentType());
        return repo.save(products);
    }

    public void deleteProduct(int id) {
        repo.deleteById(id);
    }

    public List<Products> searchProducts(String keyword) {
        return repo.searchProducts(keyword);
    }
}
