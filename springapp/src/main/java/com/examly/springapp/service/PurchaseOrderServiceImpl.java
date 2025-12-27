package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import com.examly.springapp.model.PurchaseOrder;
import com.examly.springapp.repository.PurchaseOrderRepo;

@Service
public class PurchaseOrderServiceImpl implements PurchaseOrderService {

    @Autowired
    private PurchaseOrderRepo purchaseOrderRepo;

    @Override
    public PurchaseOrder addPurchaseOrder(PurchaseOrder po)
    {
        return purchaseOrderRepo.save(po);
    }
    @Override
    public List<PurchaseOrder> getAllPurchaseOrders()
    {
        return purchaseOrderRepo.findAll();
    }

    @Override
    public PurchaseOrder getPurchaseOrderById(int id)
    {
        return purchaseOrderRepo.findById(id).orElse(null);
    }

    @Override
    public PurchaseOrder updatePurchaseOrder(int id,PurchaseOrder updatedPo)
    {
        PurchaseOrder existing=purchaseOrderRepo.findById(id).orElse(null);
        if(existing==null) 
        {
            return null;
        }
           existing.setOrderNumber(updatedPo.getOrderNumber());
           existing.setOrderDate(updatedPo.getOrderDate());
           existing.setStatus(updatedPo.getStatus());
           existing.setSupplier(updatedPo.getSupplier());
           return purchaseOrderRepo.save(existing);
    }

}
