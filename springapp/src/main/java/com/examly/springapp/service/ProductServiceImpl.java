package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import com.examly.springapp.model.Product;
import com.examly.springapp.repository.ProductRepo;

@Service
public class ProductServiceImpl implements ProductService 
{

    @Autowired
    private ProductRepo productRepo;

    @Override
    public Product addProduct(Product product)
    {
        return productRepo.save(product);
    }
    @Override
    public List<Product> getAllProducts()
    {
        return productRepo.findAll();
    }
    @Override
    public Product getProductById(int id)
    {
        return productRepo.findById(id).orElse(null);
    }
    @Override
    public Product updateProduct(int id,Product updatedProduct)
    {
        Product existing=productRepo.findById(id).orElse(null);
        if(existing==null)
        {
            return null;
        }
        existing.setProductName(updatedProduct.getProductName());
        existing.setDescription(updatedProduct.getDescription());
        existing.setStockQuantity(updatedProduct.getStockQuantity());
        existing.setPrice(updatedProduct.getPrice());
        return productRepo.save(existing);
    }

    @Override
    public void deleteProduct(int id)
    {
        productRepo.deleteById(id);
    }

}
    

