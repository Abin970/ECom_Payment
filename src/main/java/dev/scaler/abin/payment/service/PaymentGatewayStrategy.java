package dev.scaler.abin.payment.service;

import java.util.Random;

public class PaymentGatewayStrategy {

    private static Random random = new Random();
    private final StripePayementGatewayAdapter stripePayementGatewayAdapter;
}
