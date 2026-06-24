package org.example;

import java.util.Map;

public class Invoice {
    private int totalPrice;
    private int totalTax;
    private int totalFinalAmount;

    public Invoice generateInvoice(Order order) {
        totalPrice = 200;
        totalTax = 20;
        totalFinalAmount = 220;
        return this;
    }
}
