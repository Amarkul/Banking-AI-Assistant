package com.banking.notification.service;

import com.banking.notification.model.NotificationRequest;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    public void sendNotification(NotificationRequest request) {
        String message = String.format(
            "Transaction Alert: %s transaction of Rs. %.2f on account %s. Description: %s",
            request.getTransactionType(),
            request.getAmount(),
            request.getAccountNumber(),
            request.getDescription()
        );
        
        sendEmail(request.getCustomerEmail(), message);
    }

    private void sendEmail(String email, String message) {
        System.out.println("Sending email to: " + email);
        System.out.println("Message: " + message);
    }

}
