package com.example.warehouse_picking.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "PICKING_TRANSACTIONS")
public class PickingTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "pick_gen")
    @SequenceGenerator(name = "pick_gen", sequenceName = "PICK_SEQ", allocationSize = 1)
    private Long id;

    private String picklistNumber;
    private String itemCode;
    private int requiredQuantity;
    private int pickedQuantity;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getPicklistNumber() { return picklistNumber; }
    public void setPicklistNumber(String picklistNumber) { this.picklistNumber = picklistNumber; }
    public String getItemCode() { return itemCode; }
    public void setItemCode(String itemCode) { this.itemCode = itemCode; }
    public int getRequiredQuantity() { return requiredQuantity; }
    public void setRequiredQuantity(int requiredQuantity) { this.requiredQuantity = requiredQuantity; }
    public int getPickedQuantity() { return pickedQuantity; }
    public void setPickedQuantity(int pickedQuantity) { this.pickedQuantity = pickedQuantity; }
}