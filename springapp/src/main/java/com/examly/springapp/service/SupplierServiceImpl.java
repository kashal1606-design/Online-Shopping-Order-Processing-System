package com.examly.springapp.service;

import com.examly.springapp.model.Supplier;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

import com.examly.springapp.repository.SupplierRepo;

@Service
public class SupplierServiceImpl implements SupplierService{

    @Autowired
    private SupplierRepo supplierRepo;

    @Override
    public Supplier addSupplier(Supplier supplier)
    {
        return supplierRepo.save(supplier);
    }

    @Override
    public List<Supplier> getAllSuppliers()
    {
        return supplierRepo.findAll();
    }

    @Override
    public Supplier getSupplierById(int id)
    {
        return supplierRepo.findById(id).orElse(null);
    }

    @Override
    public Supplier updateSupplier(int id,Supplier updatedSupplier)
    {
        Supplier existing=supplierRepo.findById(id).orElse(null);
        if(existing==null)
        {
            return null;
        }
          existing.setSupplierName(updatedSupplier.getSupplierName());
          existing.setContactNumber(updatedSupplier.getContactNumber());
          existing.setEmail(updatedSupplier.getEmail());
          existing.setAddress(updatedSupplier.getAddress());
          return supplierRepo.save(existing);
    }

}
