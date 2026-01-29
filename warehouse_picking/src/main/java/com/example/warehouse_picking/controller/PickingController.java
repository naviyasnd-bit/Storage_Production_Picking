package com.example.warehouse_picking.controller;

import com.example.warehouse_picking.entity.PickingTransaction;
import com.example.warehouse_picking.service.PickingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/warehouse")
public class PickingController {

    @Autowired
    private PickingService pickingService;

    @PostMapping("/pick")
    public String addPick(@RequestBody PickingTransaction transaction) {
        pickingService.processTransaction(transaction); // Processes 1st record fully
        return "Transaction Received. Check console for status.";
    }
}