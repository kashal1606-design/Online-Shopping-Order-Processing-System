package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.CustomerReturn;
import com.examly.springapp.repository.CustomerReturnRepo;
import java.util.List;

@Service
public class CustomerReturnServiceImpl implements CustomerReturnService {

    @Autowired
    private CustomerReturnRepo repo;

    @Override
    public CustomerReturn addCustomerReturn(CustomerReturn cr)
    {
        return repo.save(cr);
    }

    @Override
    public List<CustomerReturn> getAllCustomerReturns()
    {
        return repo.findAll();
    }

    @Override
    public CustomerReturn getCustomerReturnById(int id)
    {
        return repo.findById(id).orElse(null);
    }
    
}
