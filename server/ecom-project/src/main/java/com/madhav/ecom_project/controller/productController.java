package com.madhav.ecom_project.controller;

import com.madhav.ecom_project.model.Product;
import com.madhav.ecom_project.service.productServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class productController {

    @Autowired
    private productServices service;

    @RequestMapping("/")
    public String greet(){
        return "Hello World";
    }

    @GetMapping ("/products")
    public ResponseEntity<List<Product>> getAllProduct(){
        List<Product> list_product = service.getAllProducts();
        if(list_product != null){
            return new ResponseEntity<>(list_product, HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
    }

    @GetMapping("/product/{id}")
    public ResponseEntity<Product> getProduct(@PathVariable int id){
        Product product = service.getProduct(id);
        if(product != null){
            return new ResponseEntity<>(product, HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
    }

    @PostMapping("/product")
    public ResponseEntity<?> addProduct(@RequestPart Product product,
                                        @RequestPart MultipartFile imageFile){

        System.out.println(product);
        System.out.println(imageFile);
        try{
            Product p = service.addProduct(product, imageFile);
            System.out.println(p.toString());
            return new ResponseEntity<>( p , HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/product/{productId}/image")
    public ResponseEntity<byte[]> getImageProductById(@PathVariable int productId){
        Product product = service.getProduct(productId);
        byte[] imageFile = product.getImageData();

        return ResponseEntity.ok()
//                .contentType(MediaType.valueOf(product.getImageType()))
                .body(imageFile);
    }

    @PutMapping("/product/{id}")
    public ResponseEntity<String> updateProduct(@PathVariable int id, @RequestPart Product product,
                                                @RequestPart MultipartFile imageFile ){
        Product product1 = null;
        try {
            product1 = service.updateProduct(id, product, imageFile);
        }catch(IOException e){
            return new ResponseEntity<>("Faile to update the Data", HttpStatus.BAD_REQUEST);
        }

        if(product1 != null){
            return new ResponseEntity<>("Updated Data successfully", HttpStatus.OK);
        }else{
            return new ResponseEntity<>("Faile to update the Data", HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/product/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable int id){
        Product product1 = service.getProduct(id);
        if(product1 != null){
            service.deleteProduct(id);
            return new ResponseEntity<>("Deleted", HttpStatus.OK);
        }else{
            return new ResponseEntity<>("Product Not Founc", HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/products/search")
    public ResponseEntity<List<Product>> searchProduct (@RequestParam String keyword){
        System.out.println("Searching with : " + keyword);
        List<Product> product = service.searchProduct(keyword);
        return new ResponseEntity<>(product, HttpStatus.OK);
    }

//    @GetMapping("/cart")
//    public String Cart(){
//        return service.getCart();
//    }
}
