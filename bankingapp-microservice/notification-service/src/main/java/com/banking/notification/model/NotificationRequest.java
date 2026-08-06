package com.banking.notification.model;

public class NotificationRequest {

    private String accountNumber;
    private String customerEmail;
    private String transactionType;
    private Double amount;
    private String description;

    public NotificationRequest() {}

    public NotificationRequest(String accountNumber, String customerEmail, String transactionType, Double amount, String description) {
        this.accountNumber = accountNumber;
        this.customerEmail = customerEmail;
        this.transactionType = transactionType;
        this.amount = amount;
        this.description = description;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

}
