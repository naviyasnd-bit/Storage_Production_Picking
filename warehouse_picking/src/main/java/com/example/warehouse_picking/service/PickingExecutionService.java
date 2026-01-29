package com.example.warehouse_picking.service;

import com.example.warehouse_picking.entity.PickingTransaction;
import com.example.warehouse_picking.repository.PickingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PickingExecutionService {

    @Autowired
    private PickingRepository repository;

    @Autowired
    private PickingValidationService validationService;

    public void execute(PickingTransaction data) {
        try {
            System.out.println("Starting database process for Picklist: " + data.getPicklistNumber());
            
            // Validate data
            validationService.validate(data);
            
            // Save to Oracle (Requires PICK_SEQ to exist in the database)
            repository.save(data);
            
            System.out.println("SUCCESS: Item " + data.getItemCode() + " saved successfully.");
        } catch (Exception e) {
            System.out.println("ERROR: Operation failed: " + e.getMessage());
        } finally {
            System.out.println("FINISHED: Transaction cycle completed.");
            System.out.println("------------------------------------");
        }
    }
}