package com.klef.fsad.exam.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.order;
import com.klef.fsad.exam.repository.orderrepository;

@Service
public class orderservice 
{
    @Autowired
    private orderrepository repo;

    public order addOrder(order o) 
    {
        return repo.save(o);
    }

    public List<order> getAllOrders() 
    {
        return repo.findAll();
    }
}