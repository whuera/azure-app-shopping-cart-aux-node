package com.app.mobilpymes.shoppingcart.services;

import com.app.mobilpymes.shoppingcart.entity.Customer;

import java.util.List;

public
interface CustomerService {
    public Customer createCustomer(Customer customer);

    public Customer updateCustomer(Customer customer);

    public Customer deleteCustomer(long id);

    public Customer getCustomer(Long id);

    public List<Customer> listAllCustomer();

    public Customer getLatestCustomer();

    public Customer findByEmail(String email);

    /**
     * Verifica que el cliente exista con ese email+documentId y guarda la contraseña hasheada.
     * @return el Customer actualizado, o null si los datos no coinciden.
     */
    public Customer setupCredentials(String email, String documentId, String rawPassword);

    /**
     * Autentica al cliente: busca por email y compara la contraseña con BCrypt.
     * @return el Customer si las credenciales son válidas, null si no coinciden.
     */
    public Customer login(String email, String rawPassword);

    /**
     * Lista clientes registrados que hayan hecho login al menos una vez.
     */
    public List<Customer> listLoggedInCustomers();

    /**
     * Verifica que exista un cliente con ese email+documentId.
     * @return el Customer si existe, null si no.
     */
    public Customer verifyIdentity(String email, String documentId);
}
