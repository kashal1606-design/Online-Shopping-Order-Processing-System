package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.service.SupplierService;
import com.examly.springapp.model.Supplier;

@RestController
@RequestMapping("/api/suppliers")
@CrossOrigin(origins="*")
public class SupplierController {

    @Autowired
    private SupplierService supplierService;

    @GetMapping
    public ResponseEntity<List<Supplier>> getAllSuppliers()
    {
        List<Supplier> list=supplierService.getAllSuppliers();
        return new ResponseEntity<>(list,HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Supplier> getSupplierById(@PathVariable int id)
    {
        Supplier supplier=supplierService.getSupplierById(id);
        return new ResponseEntity<>(supplier,HttpStatus.OK);
    }
    
    @PostMapping
    public ResponseEntity<Supplier> addSupplier(@RequestBody Supplier supplier)
    {
        Supplier saved=supplierService.addSupplier(supplier);
        return new ResponseEntity<>(saved,HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public  ResponseEntity<Supplier> updateSupplier(@PathVariable int id,@RequestBody Supplier supplier)
    {
        Supplier updated=supplierService.updateSupplier(id, supplier);
        return new ResponseEntity<>(updated,HttpStatus.OK);
    }


}
