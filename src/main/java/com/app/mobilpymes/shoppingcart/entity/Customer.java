package com.app.mobilpymes.shoppingcart.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Builder;
import lombok.Data;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "customer")
@Data
@Builder
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String status;
    private String firstName;
    private String lastName;
    private String email;
    private String documentId;
    private String phoneNumber;
    private String imageCustomer;

    @Lob
    @Column(name = "comment", columnDefinition = "TEXT")
    private String comment;

    @JsonIgnore
    @Column(name = "password", nullable = true)
    private String password;

    @Column(name = "last_login_at")
    private LocalDateTime lastLoginAt;

    @Column(name = "type", length = 20)
    private String type;

    @Column(name = "observation", length = 200)
    private String observation;

    @Column(name = "canal", length = 100)
    private String canal;

    @Column(name = "appsource", length = 50)
    private String appsource;

    public Customer() {}

    public Customer(Long id, String status, String firstName, String lastName,
                    String email, String documentId, String phoneNumber, String imageCustomer,
                    String comment, String password, LocalDateTime lastLoginAt,
                    String type, String observation, String canal, String appsource) {
        this.id = id;
        this.status = status;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.documentId = documentId;
        this.phoneNumber = phoneNumber;
        this.imageCustomer = imageCustomer;
        this.comment = comment;
        this.password = password;
        this.lastLoginAt = lastLoginAt;
        this.type = type;
        this.observation = observation;
        this.canal = canal;
        this.appsource = appsource;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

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

    public String getImageCustomer() { return imageCustomer; }
    public void setImageCustomer(String imageCustomer) { this.imageCustomer = imageCustomer; }

    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public LocalDateTime getLastLoginAt() { return lastLoginAt; }
    public void setLastLoginAt(LocalDateTime lastLoginAt) { this.lastLoginAt = lastLoginAt; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getObservation() { return observation; }
    public void setObservation(String observation) { this.observation = observation; }

    public String getCanal() { return canal; }
    public void setCanal(String canal) { this.canal = canal; }

    public String getAppsource() { return appsource; }
    public void setAppsource(String appsource) { this.appsource = appsource; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long id;
        private String status;
        private String firstName;
        private String lastName;
        private String email;
        private String documentId;
        private String phoneNumber;
        private String imageCustomer;
        private String comment;
        private String password;
        private LocalDateTime lastLoginAt;
        private String type;
        private String observation;
        private String canal;
        private String appsource;

        public Builder id(Long id) { this.id = id; return this; }
        public Builder status(String status) { this.status = status; return this; }
        public Builder firstName(String firstName) { this.firstName = firstName; return this; }
        public Builder lastName(String lastName) { this.lastName = lastName; return this; }
        public Builder email(String email) { this.email = email; return this; }
        public Builder documentId(String documentId) { this.documentId = documentId; return this; }
        public Builder phoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; return this; }
        public Builder imageCustomer(String imageCustomer) { this.imageCustomer = imageCustomer; return this; }
        public Builder comment(String comment) { this.comment = comment; return this; }
        public Builder password(String password) { this.password = password; return this; }
        public Builder lastLoginAt(LocalDateTime lastLoginAt) { this.lastLoginAt = lastLoginAt; return this; }
        public Builder type(String type) { this.type = type; return this; }
        public Builder observation(String observation) { this.observation = observation; return this; }
        public Builder canal(String canal) { this.canal = canal; return this; }
        public Builder appsource(String appsource) { this.appsource = appsource; return this; }

        public Customer build() {
            return new Customer(id, status, firstName, lastName, email, documentId, phoneNumber, imageCustomer, comment, password, lastLoginAt, type, observation, canal, appsource);
        }
    }
}
