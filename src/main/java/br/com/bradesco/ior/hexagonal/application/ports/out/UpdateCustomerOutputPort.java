package br.com.bradesco.ior.hexagonal.application.ports.out;

import br.com.bradesco.ior.hexagonal.application.core.domain.Customer;

public interface UpdateCustomerOutputPort {
    void update(Customer customer);
}
