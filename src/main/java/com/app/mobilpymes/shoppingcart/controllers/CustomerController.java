package com.app.mobilpymes.shoppingcart.controllers;

import com.app.mobilpymes.shoppingcart.dto.LoginRequest;
import com.app.mobilpymes.shoppingcart.dto.LoginResponse;
import com.app.mobilpymes.shoppingcart.dto.SetupCredentialsRequest;
import com.app.mobilpymes.shoppingcart.entity.Customer;
import com.app.mobilpymes.shoppingcart.services.CustomerService;
import com.app.mobilpymes.shoppingcart.utils.ShoppingCartHelper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import javax.validation.Valid;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(value = "/api/customer")
@CrossOrigin
public class CustomerController {

    private static final Logger logger = LoggerFactory.getLogger(CustomerController.class);

    @Autowired
    private CustomerService customerService;

    @PostMapping("create")
    public ResponseEntity<Customer> createCustomer(@Valid @RequestBody Customer customer, BindingResult result) {
        if (result.hasErrors()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, ShoppingCartHelper.formatMessage(result));
        }
        Customer customerCreate = customerService.createCustomer(customer);
        return ResponseEntity.status(HttpStatus.CREATED).body(customerCreate);
    }

    @GetMapping("/customers")
    public ResponseEntity<List<Customer>> getAllCustomers() {
        return ResponseEntity.ok(customerService.listAllCustomer());
    }

    @GetMapping("/logged-in")
    public ResponseEntity<List<Customer>> getLoggedInCustomers() {
        return ResponseEntity.ok(customerService.listLoggedInCustomers());
    }

    @GetMapping("/verify-identity")
    public ResponseEntity<?> verifyIdentity(
            @RequestParam String email,
            @RequestParam String documentId) {
        Customer customer = customerService.verifyIdentity(email, documentId);
        if (customer == null) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "No encontramos un cliente registrado con ese correo y documento."));
        }
        return ResponseEntity.ok(Map.of("message", "Identidad verificada.", "found", true));
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<Customer> updateCustomer(@PathVariable("id") Long id, @RequestBody Customer customer) {
        customer.setId(id);
        Customer customerDB = customerService.updateCustomer(customer);
        if (customerDB == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(customerDB);
    }

    @GetMapping("/latest")
    public ResponseEntity<Map<String, Object>> getLatestCustomer() {
        Map<String, Object> result = new HashMap<>();
        Customer latestCustomer = customerService.getLatestCustomer();
        if (latestCustomer == null) {
            logger.warn("GET /api/customer/latest - no customer found");
            result.put("message", "No customer found");
            result.put("success", false);
            result.put("data", null);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(result);
        }
        String customerInfo = "id=" + latestCustomer.getId();
        if (latestCustomer.getFirstName() != null) {
            customerInfo += ", name=" + latestCustomer.getFirstName();
        }
        logger.info("GET /api/customer/latest - success - {}", customerInfo);
        result.put("message", "Latest customer retrieved successfully");
        result.put("success", true);
        result.put("data", latestCustomer);
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }

    /**
     * POST /api/customer/login
     * Body: { "email": "...", "password": "..." }
     * Response 200: LoginResponse con datos del cliente
     * Response 401: credenciales inválidas
     */
    @PostMapping("login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request, BindingResult result) {
        if (result.hasErrors()) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("message", ShoppingCartHelper.formatMessage(result)));
        }
        Customer customer = customerService.login(request.getEmail(), request.getPassword());
        if (customer == null) {
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Correo o contraseña incorrectos."));
        }
        return ResponseEntity.ok(LoginResponse.from(customer));
    }

    /**
     * POST /api/customer/setup-credentials
     * Body: { "email": "...", "documentId": "...", "password": "..." }
     * Response 200: { "message": "Credenciales configuradas exitosamente." }
     * Response 404: cliente no encontrado con ese email+documentId
     */
    @PostMapping("setup-credentials")
    public ResponseEntity<?> setupCredentials(@Valid @RequestBody SetupCredentialsRequest request, BindingResult result) {
        if (result.hasErrors()) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("message", ShoppingCartHelper.formatMessage(result)));
        }
        Customer updated = customerService.setupCredentials(
                request.getEmail(), request.getDocumentId(), request.getPassword());
        if (updated == null) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "No encontramos un cliente registrado con ese correo y documento de identidad."));
        }
        return ResponseEntity.ok(Map.of("message", "Credenciales configuradas exitosamente."));
    }
}
