package com.examly.springapp.controller;

import com.examly.springapp.model.PurchaseOrder;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import com.examly.springapp.service.PurchaseOrderService;

import java.util.List;

@RestController
@RequestMapping("/api/purchase-orders")
@CrossOrigin(origins="*")

public class PurchaseOrderController {
    
    @Autowired
    private PurchaseOrderService purchaseOrderService;

    @GetMapping
    public ResponseEntity<List<PurchaseOrder>> getAllPurchaseOrders()
    {
        List<PurchaseOrder> list= purchaseOrderService.getAllPurchaseOrders();
        return new ResponseEntity<>(list,HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PurchaseOrder> getPurchaseOrderById(@PathVariable int id)
    {
        PurchaseOrder po=purchaseOrderService.getPurchaseOrderById(id);
        return new ResponseEntity<>(po,HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<PurchaseOrder> addPurchaseOrder(@RequestBody PurchaseOrder po)
    {
        PurchaseOrder saved=purchaseOrderService.addPurchaseOrder(po);
        return new ResponseEntity<>(saved,HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PurchaseOrder>  updatePurchaseOrder(@PathVariable int id,@RequestBody PurchaseOrder po)
    {
        PurchaseOrder updated=purchaseOrderService.updatePurchaseOrder(id, po);
        return new ResponseEntity<>(updated,HttpStatus.OK);
    }
}
