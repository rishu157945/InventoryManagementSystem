package org.example;

public class UPIPaymentMode implements PaymentMode{
    @Override
    public boolean pay() {
        System.out.println("Payment done through UPI");
        return true;
    }
}
