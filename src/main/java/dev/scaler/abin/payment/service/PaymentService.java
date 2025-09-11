package dev.scaler.abin.payment.service;


import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    public String createPaymentLink(Long orderId){
        //1. Get the order details from the order service
        //2. Get a payment gateway based upon a `strategy`
        //3. Call the payment gateway to create a payment link
        //4. Return the payment link

        return "";
    }
}
