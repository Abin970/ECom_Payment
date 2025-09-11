package dev.scaler.abin.payment.adapters.paymentgateways;

public interface PaymentGatewayAdapter {

    String createPaymentLink(Long price) throws Exception;
}
