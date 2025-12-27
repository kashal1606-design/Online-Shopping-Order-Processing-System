package com.examly.springapp.controller;

import com.examly.springapp.model.CustomerReturn;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.service.CustomerReturnService;
import com.examly.springapp.service.ProductService;
import com.examly.springapp.model.Product;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@RestController
@RequestMapping("/api/customer-returns")
@CrossOrigin(origins="*")

public class CustomerReturnController {

   @Autowired
   private CustomerReturnService customerReturnService;

   @Autowired
   private ProductService productService;

    @GetMapping
    public ResponseEntity<List<CustomerReturn>> getAll()
    {
        List<CustomerReturn> list=customerReturnService.getAllCustomerReturns();
        return new ResponseEntity<>(list,HttpStatus.OK);
    }
    @PostMapping
    public ResponseEntity<CustomerReturn> addCustomerReturn(@RequestBody CustomerReturn cr)
    {
       if(cr==null || cr.getProduct()==null || cr.getProduct().getProductId()==0){
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
       }
       Product p=productService.getProductById(cr.getProduct().getProductId());
       if(p==null)
       {
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
       }
       cr.setProduct(p);
       CustomerReturn saved=customerReturnService.addCustomerReturn(cr);
       return new ResponseEntity<>(saved,HttpStatus.CREATED);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<CustomerReturn> getById(@PathVariable int id)
    {
        CustomerReturn cr=customerReturnService.getCustomerReturnById(id);
        if(cr==null)
        {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(cr,HttpStatus.OK);
    }
}
