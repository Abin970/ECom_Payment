package dev.scaler.abin.payment.service;

import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import dev.scaler.abin.payment.adapters.paymentgateways.PaymentGatewayAdapter;
import dev.scaler.abin.payment.adapters.paymentgateways.RazorpayPaymentGatewayAdapter;
import dev.scaler.abin.payment.adapters.paymentgateways.StripePaymentGatewayAdapter;

@Component
public class PaymentGatewayStrategy {

    private static Random random = new Random();
    @Autowired
    private StripePaymentGatewayAdapter stripeGatewayAdapter;
    
    @Autowired
    private RazorpayPaymentGatewayAdapter razorpayGatewayAdapter;
    
    public PaymentGatewayAdapter getPaymentGateway() {
    	 int isEven = random.nextInt(100);
        
         if (isEven % 2 == 0) {
             return razorpayGatewayAdapter;
         } else {
             return stripeGatewayAdapter;
         }
//    	return stripePaymentGatewayAdapter;
    }
}
