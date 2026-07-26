package com.app.mobilpymes.shoppingcart.dto;

import com.app.mobilpymes.shoppingcart.entity.Customer;

public class LoginResponse {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String documentId;
    private String phoneNumber;
    private String accountNumber;
    private String status;

    public LoginResponse() {}

    public static LoginResponse from(Customer customer) {
        LoginResponse response = new LoginResponse();
        response.setId(customer.getId());
        response.setFirstName(customer.getFirstName());
        response.setLastName(customer.getLastName());
        response.setEmail(customer.getEmail());
        response.setDocumentId(customer.getDocumentId());
        response.setPhoneNumber(customer.getPhoneNumber());
        response.setStatus(customer.getStatus());
        response.setAccountNumber(generateAccountNumber(customer.getId()));
        return response;
    }

    private static String generateAccountNumber(Long id) {
        if (id == null) return "PF-0000-0000-0000";
        String padded = String.format("%012d", id);
        return "PF-" + padded.substring(0, 4) + "-" + padded.substring(4, 8) + "-" + padded.substring(8);
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getDocumentId() { return documentId; }
    public void setDocumentId(String documentId) { this.documentId = documentId; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
