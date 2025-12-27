package com.examly.springapp.repository;

import com.examly.springapp.model.PurchaseOrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PurchaseOrderItemRepo extends JpaRepository<PurchaseOrderItem,Integer> {

    List<PurchaseOrderItem> findByPurchaseOrder_PurchaseOrderId(int orderId);
}
