package com.sudan.ecom.controller;

import com.sudan.ecom.model.Products;
import com.sudan.ecom.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jackson.autoconfigure.JacksonProperties;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class ProductController {

    @Autowired
    private ProductService service;


    @RequestMapping("/")
    public String greet() {
        return "Hi";
    }

    @GetMapping("/products")
    public ResponseEntity<List<Products>> getAllProduct() {
        return new ResponseEntity<>(service.getAllProducts(), HttpStatus.FOUND);
    }
    @GetMapping("/products/{id}")
    public ResponseEntity<Products> getProduct(@PathVariable int id) {

        Products products = service.getProductById(id);
        if(products != null)
         return new ResponseEntity<>(products, HttpStatus.OK);
        else
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @PostMapping("/product")
    public ResponseEntity<?> addProduct(
            @RequestPart("product") Products product,
            @RequestPart("imageFile") MultipartFile imageFile) {

        try {
            Products savedProduct = service.addProduct(product, imageFile);
            return new ResponseEntity<>(savedProduct, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @GetMapping("/product/{id}/image")
    public ResponseEntity<byte[]> getImage(@PathVariable Integer id) {

        Products product = service.getProductById(id);

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(product.getImageType()))
                .body(product.getImageData());
    }


}
