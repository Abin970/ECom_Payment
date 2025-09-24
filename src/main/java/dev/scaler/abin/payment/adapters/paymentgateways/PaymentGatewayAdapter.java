package dev.scaler.abin.payment.adapters.paymentgateways;

import dev.scaler.abin.payment.dtos.CreatePaymentLinkDto;

public interface PaymentGatewayAdapter {

    String createPaymentLink(CreatePaymentLinkDto request) throws Exception;
}
