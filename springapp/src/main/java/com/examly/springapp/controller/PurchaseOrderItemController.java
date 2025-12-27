package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.PurchaseOrderItem;
import com.examly.springapp.service.PurchaseOrderItemService;
import java.util.List;

@RestController
@RequestMapping("/api/purchase-order-items")
@CrossOrigin(origins = "*")
public class PurchaseOrderItemController {

    @Autowired
    private PurchaseOrderItemService itemService;

    @PostMapping
    public ResponseEntity<PurchaseOrderItem> addItem(@RequestBody PurchaseOrderItem item)
    {
        PurchaseOrderItem saved=itemService.addPurchaseOrderItem(item);
        return new ResponseEntity<>(saved,HttpStatus.CREATED);
    }

    @GetMapping("/order/{orderId}")
    public ResponseEntity<List<PurchaseOrderItem>> getItems(@PathVariable int orderId)
    {
        List<PurchaseOrderItem> list=itemService.getItemsByOrderId(orderId);
        return new ResponseEntity<>(list,HttpStatus.OK);
    }
}