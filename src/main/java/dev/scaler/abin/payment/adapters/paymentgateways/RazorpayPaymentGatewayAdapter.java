package dev.scaler.abin.payment.adapters.paymentgateways;

public class RazorpayPaymentGatewayAdapter implements PaymentGatewayAdapter {

    @Override
    public String createPaymentLink(Long price) throws Exception {
        // Call the Razorpay API to create a payment link

        return "https://razorpay.com/pay/" + price;
    }
}
