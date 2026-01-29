package com.example.warehouse_picking.repository;

import com.example.warehouse_picking.entity.PickingTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PickingRepository extends JpaRepository<PickingTransaction, Long> {
}