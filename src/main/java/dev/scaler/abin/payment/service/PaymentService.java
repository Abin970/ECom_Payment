package dev.scaler.abin.payment.service;


import org.springframework.stereotype.Service;

import dev.scaler.abin.payment.adapters.paymentgateways.PaymentGatewayAdapter;
import dev.scaler.abin.payment.dtos.CreatePaymentLinkDto;

@Service
public class PaymentService {
	 private final PaymentGatewayStrategy paymentGatewayStrategy;

	 public PaymentService(PaymentGatewayStrategy paymentGatewayStrategy) {
		 this.paymentGatewayStrategy = paymentGatewayStrategy;
	 }

    public String createPaymentLink(String orderId){
        //1. Get the order details from the order service
    	// restTemplate.getForObject("http://orderservice.naman.dev/orders/{orderId}", Order.class, orderId);
        // price = order.getPrice();
    	Long price = 123l;
    	
        //2. Get a payment gateway based upon a `strategy`
    	PaymentGatewayAdapter paymentGatewayAdapter = paymentGatewayStrategy.getPaymentGateway();
        
    	String url = "";
    	//3. Call the payment gateway to create a payment link
    	 try {
    		 CreatePaymentLinkDto request = new CreatePaymentLinkDto(5000l,orderId,"9805123467","my_name","me@somewhere.com");
             url = paymentGatewayAdapter.createPaymentLink(request);
         } catch (Exception e) {
             e.printStackTrace();
         }
        
    	//4. Return the payment link
        return url;
    }
}
