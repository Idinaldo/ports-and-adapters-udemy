package br.com.bradesco.ior.hexagonal.application.ports.in;

import br.com.bradesco.ior.hexagonal.application.core.domain.Customer;

public interface UpdateCustomerInputPort {
    void update(Customer customer, String zipCode);
}
