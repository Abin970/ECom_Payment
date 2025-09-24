package dev.scaler.abin.payment.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import dev.scaler.abin.payment.dtos.CreatePaymentLinkDto;
import dev.scaler.abin.payment.service.PaymentService;

@RestController
@RequestMapping("/payment")
public class PaymentController {
	
	@Autowired
    private PaymentService paymentService;
	
	@PostMapping
    public String createPaymentLink(@RequestBody CreatePaymentLinkDto paymentRequestDto) {
       return paymentService.createPaymentLink(paymentRequestDto.getOrderId());
    }

}
