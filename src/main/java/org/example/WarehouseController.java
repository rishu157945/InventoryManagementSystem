package org.example;

import java.util.ArrayList;
import java.util.List;

public class WarehouseController {

    private List<Warehouse> warehouses;
    private WarehouseSelectionStrategy warehouseSelectionStrategy;

    public WarehouseController(List<Warehouse> warehouses, WarehouseSelectionStrategy warehouseSelectionStrategy) {
        this.warehouses = warehouses;
        this.warehouseSelectionStrategy = warehouseSelectionStrategy;
    }

    public void addWarehouse(Warehouse warehouse) {
        this.warehouses.add(warehouse);
    }

    public void removeWarehouse(Warehouse warehouse) {
        this.warehouses.remove(warehouse);
    }

    public Warehouse selectWarehouse(WarehouseSelectionStrategy selectionStrategy) {
        this.warehouseSelectionStrategy = selectionStrategy;
        return this.warehouseSelectionStrategy.selectWarehouse(warehouses);
    }
}
