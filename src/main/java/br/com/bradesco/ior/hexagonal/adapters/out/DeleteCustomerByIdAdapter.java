package br.com.bradesco.ior.hexagonal.adapters.out;

import br.com.bradesco.ior.hexagonal.adapters.out.repository.CustomerRepository;
import br.com.bradesco.ior.hexagonal.adapters.out.repository.mapper.CustomerEntityMapper;
import br.com.bradesco.ior.hexagonal.application.ports.out.DeleteCustomerByIdOutputPort;
import org.springframework.stereotype.Component;

@Component
public class DeleteCustomerByIdAdapter implements DeleteCustomerByIdOutputPort {

    private final CustomerRepository customerRepository;

    public DeleteCustomerByIdAdapter(CustomerRepository customerRepository, CustomerEntityMapper customerEntityMapper) {
        this.customerRepository = customerRepository;
    }

    @Override
    public void delete(String id) {
        customerRepository.deleteById(id);
    }
}
