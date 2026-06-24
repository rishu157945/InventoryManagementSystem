package org.example;

import java.util.Map;

public class Warehouse {

    private Inventory inventory;
    private Address address;

    public void addItemToInventory(Map<Integer,Integer> productCategoryAndCountMap) {
        //
    }

    public void removeItemFromInventory(Map<Integer,Integer> productCategoryAndCountMap) {
        inventory.removeItems(productCategoryAndCountMap);
    }

    public Inventory getInventory() {
        return inventory;
    }

    public void setInventory(Inventory inventory) {
        this.inventory = inventory;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }
}
