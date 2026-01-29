package com.example.warehouse_picking.service;

import com.example.warehouse_picking.entity.PickingTransaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PickingServiceImpl implements PickingService {

    @Autowired
    private PickingExecutionService executionService;

    @Override
    public void processTransaction(PickingTransaction transaction) {
        // This ensures the execution finishes before moving to the next request
        executionService.execute(transaction);
    }
}