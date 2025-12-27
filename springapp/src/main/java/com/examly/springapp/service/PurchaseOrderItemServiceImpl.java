package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.PurchaseOrder;
import com.examly.springapp.model.Product;
import com.examly.springapp.model.PurchaseOrderItem;
import com.examly.springapp.repository.PurchaseOrderItemRepo;
import com.examly.springapp.repository.ProductRepo;
import com.examly.springapp.repository.PurchaseOrderRepo;
import java.util.List;

@Service
public class PurchaseOrderItemServiceImpl implements PurchaseOrderItemService
{

    @Autowired
    private PurchaseOrderItemRepo itemRepo;

    @Autowired
    private PurchaseOrderRepo orderRepo;

    @Autowired
    private ProductRepo productRepo;

    @Override
    public PurchaseOrderItem addPurchaseOrderItem(PurchaseOrderItem item)
    {
        if(item.getPurchaseOrder()!= null && item.getPurchaseOrder().getPurchaseOrderId()!=0)
        {
            PurchaseOrder po=orderRepo.findById(item.getPurchaseOrder().getPurchaseOrderId()).orElse(null);
            item.setPurchaseOrder(po);
        }
        if(item.getProduct()!=null && item.getProduct().getProductId()!=0)
        {
            Product p=productRepo.findById(item.getProduct().getProductId()).orElse(null);
            item.setProduct(p);
        }
        return itemRepo.save(item);
    }
    @Override
    public List<PurchaseOrderItem> getItemsByOrderId(int orderId)
    {
        return itemRepo.findByPurchaseOrder_PurchaseOrderId(orderId);
    }

}