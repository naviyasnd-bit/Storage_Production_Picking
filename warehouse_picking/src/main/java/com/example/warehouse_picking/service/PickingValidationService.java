package com.example.warehouse_picking.service;

import com.example.warehouse_picking.entity.PickingTransaction;
import com.example.warehouse_picking.exception.InvalidPickingException;
import org.springframework.stereotype.Service;

@Service
public class PickingValidationService {
    public void validate(PickingTransaction data) {
        if (data.getPickedQuantity() > data.getRequiredQuantity()) {
            throw new InvalidPickingException("Picked quantity cannot exceed required quantity");
        }
    }
}

