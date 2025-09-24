package dev.scaler.abin.payment.adapters.paymentgateways;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;

@Configuration
public class RazorpayConfig {
	
	@Value("${razpay.id}")
    private String razorpayId;
	
	@Value("${razpay.secret}")
    private String razorpaySecret;
	
	@Bean
	public RazorpayClient razorpayClient() throws RazorpayException{
		return new RazorpayClient(razorpayId, razorpaySecret);
	}

}
