package br.com.bradesco.ior.hexagonal.application.ports.in;

public interface DeleteCustomerByIdInputPort {
    void delete(String id);
}
