package com.sanket.ecomm_proj1.controller;


import com.sanket.ecomm_proj1.model.Product;
import com.sanket.ecomm_proj1.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.awt.*;
import java.util.List;
@CrossOrigin
@RestController
@RequestMapping("/api")
public class ProductController {

    @Autowired
    private ProductService service;

    @GetMapping("/")
    public String getHello(){
        return "Helliowww";
    }

    @GetMapping("/products")
    public ResponseEntity<List<Product>> getProducts(){
       return new ResponseEntity<>(service.getProducts(), HttpStatus.OK);
    }

    @GetMapping("/product/{prodId}")
    public ResponseEntity<Product> getProductById(@PathVariable int prodId){

        Product prod= service.getProductById(prodId);
        if(prod !=null)
            return new ResponseEntity<>(prod,HttpStatus.OK);
        else
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//       return service.getProductById(prodId);
    }

    @PostMapping("/product")
    public ResponseEntity<?> addProduct(@RequestPart Product product, @RequestPart MultipartFile imageFile){
        try{
            System.out.println("recieved items product:"+product +" image:"+imageFile);
            Product product1 = service.addProduct(product,imageFile);
            System.out.println("added to db product:"+product1 );

            return new ResponseEntity<>(product1,HttpStatus.CREATED);
        }catch (Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);

        }
    }
    @GetMapping("/product/{prodId}/image")
   public ResponseEntity<byte[]> getImagebyId(@PathVariable int prodId){
        Product product = service.getProductById(prodId);
        try {
            byte[] imageFile = product.getImageDate();
        return new  ResponseEntity<>(imageFile,HttpStatus.OK);
//        return new  ResponseEntity<>(service.getImageById(prodId),HttpStatus.OK);

        }catch (Exception e){
        return new  ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);

        }

    }
//    {
//        try{
//            System.out.println("recieved items product:"+product +" image:"+imageFile);
//            Product product1 = service.addProduct(product,imageFile);
//            System.out.println("added to db product:"+product1 );
//
//            return new ResponseEntity<>(product1,HttpStatus.CREATED);
//        }catch (Exception e){
//            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
//
//        }
//    }
}
