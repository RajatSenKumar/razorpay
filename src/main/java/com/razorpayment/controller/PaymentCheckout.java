package com.razorpayment.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PaymentCheckout {

    private static final Logger logger = LoggerFactory.getLogger(PaymentCheckout.class);

    @GetMapping("/payment")
    @Cacheable(value = "paymentPage", key = "'paymentPage'")
    public ResponseEntity<String> showPaymentPage() {
        try {
            logger.debug("Navigating to payment page");
            return new ResponseEntity<>("Navigating to payment page", HttpStatus.OK);
        } catch (Exception e) {
            logger.error("Error occurred while navigating to payment page: {}", e.getMessage(), e);
            return new ResponseEntity<>("Error occurred while navigating to payment page", HttpStatus.INTERNAL_SERVER_ERROR);
        } finally {
            logger.debug("Finally block executed after payment page navigation attempt.");
        }
    }
}