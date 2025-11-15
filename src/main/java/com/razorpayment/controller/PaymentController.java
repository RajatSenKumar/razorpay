package com.razorpayment.controller;

import com.razorpay.*;
import com.razorpayment.payload.OrderRequest;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/api")
public class PaymentController {

    private static final Logger logger = LoggerFactory.getLogger(PaymentController.class);

    @PostMapping("/create-order")
    @Cacheable(value = "orders", key = "#order.amount")
    public ResponseEntity<String> createOrder(@RequestBody OrderRequest order) {
        RazorpayClient razorpay = null;
        try {
            logger.info("Creating order for amount: {} and currency: {}", order.getAmount(), order.getCurrency());
            if (order.getAmount() <= 0) {
                throw new IllegalArgumentException("Amount must be greater than 0");
            }
            razorpay = new RazorpayClient("rzp_test_tQI7Og3LhVZJGa", "MlpRUskdUgvLTx6HHjrfHroY");
            JSONObject orderRequest = new JSONObject();
            orderRequest.put("amount", order.getAmount() * 100);
            orderRequest.put("currency", "INR");
            orderRequest.put("receipt", "receipt#1");
            JSONObject notes = new JSONObject();
            notes.put("notes_key_1", "Tea, Earl Grey, Hot");
            orderRequest.put("notes", notes);
            Order orderResponse = razorpay.orders.create(orderRequest);
            logger.info("Order created with ID: {}", orderResponse.get("id").toString());
            return new ResponseEntity<>(orderResponse.get("id").toString(), HttpStatus.CREATED);
        } catch (RazorpayException e) {
            logger.error("Razorpay API Error: {}", e.getMessage(), e);
            return new ResponseEntity<>("Razorpay API Error: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }  catch (IllegalArgumentException e) {
            logger.error("Invalid input error: {}", e.getMessage(), e);
            return new ResponseEntity<>("Invalid input error: " + e.getMessage(), HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            logger.error("Unexpected error: {}", e.getMessage(), e);
            return new ResponseEntity<>("Internal Server Error: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        } finally {
            if (razorpay != null) {
                logger.info("Razorpay client initialized successfully.");
            }
            logger.info("createOrder method execution completed.");
        }
    }
}