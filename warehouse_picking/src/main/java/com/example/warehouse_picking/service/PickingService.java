package com.example.warehouse_picking.service;

import com.example.warehouse_picking.entity.PickingTransaction;

public interface PickingService {
    void processTransaction(PickingTransaction transaction);
}

