package com.app.mobilpymes.shoppingcart.dto;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

public class SetupCredentialsRequest {

    @NotBlank(message = "El correo es requerido")
    @Email(message = "Formato de correo inválido")
    private String email;

    @NotBlank(message = "El número de documento es requerido")
    private String documentId;

    @NotBlank(message = "La contraseña es requerida")
    @Size(min = 8, message = "La contraseña debe tener al menos 8 caracteres")
    private String password;

    public SetupCredentialsRequest() {}

    public SetupCredentialsRequest(String email, String documentId, String password) {
        this.email = email;
        this.documentId = documentId;
        this.password = password;
    }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getDocumentId() { return documentId; }
    public void setDocumentId(String documentId) { this.documentId = documentId; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
