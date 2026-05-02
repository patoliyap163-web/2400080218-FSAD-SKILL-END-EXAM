package com.klef.fsad.exam.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klef.fsad.exam.model.Invoice;
import com.klef.fsad.exam.service.InvoiceService;

@RestController
@RequestMapping("/invoice")
public class InvoiceController 
{
    @Autowired
    private InvoiceService service;

    @PostMapping("/add")
    public Invoice add(@RequestBody Invoice i) 
    {
        return service.add(i);
    }

    @GetMapping("/all")
    public List<Invoice> getAll() 
    {
        return service.getAll();
    }
}