package com.examly.springapp.service;

import com.examly.springapp.model.PurchaseOrder;
import java.util.List;

public interface PurchaseOrderService {

    PurchaseOrder addPurchaseOrder(PurchaseOrder po);
    List<PurchaseOrder> getAllPurchaseOrders();
    PurchaseOrder updatePurchaseOrder(int id,PurchaseOrder updatedPO);
    PurchaseOrder getPurchaseOrderById(int id);
    
}