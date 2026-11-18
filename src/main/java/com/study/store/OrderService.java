package com.study.store;

public class OrderService implements PaymentService{
    @Override
    public void placeOrder(double amount) {
        var paymentService = new StripePaymentService();
        paymentService.processPayment(10);
    }
}
