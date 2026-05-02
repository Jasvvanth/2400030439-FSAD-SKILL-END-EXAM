package com.klef.fsad.exam.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klef.fsad.exam.model.order;
import com.klef.fsad.exam.service.orderservice;

@RestController
@RequestMapping("/orders")
public class ordercontroller 
{
    @Autowired
    private orderservice service;

    @PostMapping("/add")
    public String addOrder(@RequestBody order o) 
    {
        if(o.getOrderId() == null) 
        {
            return "Order ID must not be null";
        }

        service.addOrder(o);
        return "Order added successfully";
    }

    @GetMapping("/all")
    public List<order> getAllOrders() 
    {
        return service.getAllOrders();
    }
}