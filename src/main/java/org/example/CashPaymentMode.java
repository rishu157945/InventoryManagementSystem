package org.example;

public class CashPaymentMode implements PaymentMode{
    @Override
    public boolean pay() {
        System.out.println("Payment done through cash");
        return true;
    }
}
