package br.com.bradesco.ior.hexagonal.application.ports.out;

import br.com.bradesco.ior.hexagonal.application.core.domain.Customer;

import java.util.Optional;

public interface FindCustomerByIdOutputPort {
    Optional<Customer> find(String id);
}
