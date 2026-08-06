package com.banking.notification.service;

import com.banking.notification.model.NotificationRequest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class NotificationServiceTest {

    @Autowired
    private NotificationService notificationService;

    @Test
    public void testSendNotification() {
        NotificationRequest request = new NotificationRequest(
            "ACC001", 
            "john@example.com", 
            "DEBIT", 
            500.0, 
            "Withdrawal from ATM"
        );
        
        assertDoesNotThrow(() -> notificationService.sendNotification(request));
    }

    @Test
    public void testNotificationWithValidData() {
        NotificationRequest request = new NotificationRequest(
            "ACC002", 
            "jane@example.com", 
            "CREDIT", 
            1000.0, 
            "Salary Deposit"
        );
        
        assertNotNull(request.getAccountNumber());
        assertEquals("ACC002", request.getAccountNumber());
        assertEquals("jane@example.com", request.getCustomerEmail());
        assertEquals("CREDIT", request.getTransactionType());
        assertEquals(1000.0, request.getAmount());
    }

}
