package com.examly.springapp.controller;

import com.examly.springapp.model.Product;
import com.examly.springapp.service.ProductService; 
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins="*")
public class ProductController 
{
    @Autowired
    private ProductService productService;

    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts()
    {
        List<Product> list=productService.getAllProducts();
        if(list.isEmpty())
        {
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
    return new ResponseEntity<>(list,HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getById(@PathVariable int id)
    {
        Product product=productService.getProductById(id);
        if(product==null)
        {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(product,HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Product> addProduct(@RequestBody(required=false)Product product)
    {
        if(product==null)
        {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        Product saved=productService.addProduct(product);
        return new ResponseEntity<>(saved,HttpStatus.CREATED);
    }
       
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable int id,@RequestBody Product product)
    {
       Product updated=productService.updateProduct(id, product);
       if(updated==null)
       {
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
       }
       return new ResponseEntity<>(updated,HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable int id)
    {
        productService.deleteProduct(id);
    }
}

