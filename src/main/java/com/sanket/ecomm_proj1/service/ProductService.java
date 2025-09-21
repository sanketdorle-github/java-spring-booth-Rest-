package com.sanket.ecomm_proj1.service;

import com.sanket.ecomm_proj1.model.Product;
import com.sanket.ecomm_proj1.repository.JpaRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.awt.*;
import java.io.IOException;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    private JpaRepo repo;


    public List<Product> getProducts() {
        return repo.findAll();
    }

    public Product getProductById(int id) {
        return repo.findById(id).orElse( null);
    }

    public Product addProduct(Product product, MultipartFile imageFile) throws IOException {
        product.setImageName(imageFile.getOriginalFilename());
        product.setImageType(imageFile.getContentType());
        product.setImageDate(imageFile.getBytes());

        return  repo.save(product);
    }

//    public byte[] getImageById(int imageId) {
//        Product prod= repo.findById(imageId).orElse(null);
//        return prod.getImageDate();
//    }
}
