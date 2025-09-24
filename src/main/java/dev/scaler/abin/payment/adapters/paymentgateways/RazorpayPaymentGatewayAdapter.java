package dev.scaler.abin.payment.adapters.paymentgateways;

import java.time.LocalDateTime;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.razorpay.PaymentLink;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;

import dev.scaler.abin.payment.dtos.CreatePaymentLinkDto;

@Component
public class RazorpayPaymentGatewayAdapter implements PaymentGatewayAdapter {
	
	@Autowired
	private RazorpayClient razorpayClient;

    @Override
    public String createPaymentLink(CreatePaymentLinkDto request) throws Exception {
        // Call the Razorpay API to create a payment link
    	
    	try {
    		JSONObject paymentLinkRequest = new JSONObject();
    		paymentLinkRequest.put("amount",request.getAmount());
    		paymentLinkRequest.put("currency","INR");
    		paymentLinkRequest.put("accept_partial",true);
    		paymentLinkRequest.put("first_min_partial_amount",100);
    		LocalDateTime nowPlus15mins = LocalDateTime.now().plusMinutes(15l);
    		paymentLinkRequest.put("expire_by",nowPlus15mins.getSecond());
    		paymentLinkRequest.put("reference_id",request.getOrderId());
    		paymentLinkRequest.put("description","Payment for amount");

    		JSONObject customer = new JSONObject();
    		customer.put("name", request.getName() );
    		customer.put("contact",request.getPhoneNumber());
    		customer.put("email",request.getEmail());
    		paymentLinkRequest.put("customer",customer);

    		JSONObject notify = new JSONObject();
    		notify.put("sms",true);
    		notify.put("email",true);
    		paymentLinkRequest.put("notify",notify);
    		paymentLinkRequest.put("reminder_enable",true);

    		JSONObject notes = new JSONObject();
    		notes.put("payment_for","payment request");
    		paymentLinkRequest.put("notes",notes);
    		paymentLinkRequest.put("callback_url","https://example-callback-url.com/");
    		paymentLinkRequest.put("callback_method","get");
    		PaymentLink payment = razorpayClient.paymentLink.create(paymentLinkRequest);

    		return payment.get("short_url").toString();
    	}catch(RazorpayException e) {
    		throw new RuntimeException(e.getMessage());
    	}
    }
}
