package br.com.bradesco.ior.hexagonal.adapters.out;

import br.com.bradesco.ior.hexagonal.adapters.out.repository.CustomerRepository;
import br.com.bradesco.ior.hexagonal.adapters.out.repository.entity.CustomerEntity;
import br.com.bradesco.ior.hexagonal.adapters.out.repository.mapper.CustomerEntityMapper;
import br.com.bradesco.ior.hexagonal.application.core.domain.Customer;
import br.com.bradesco.ior.hexagonal.application.ports.out.UpdateCustomerOutputPort;
import org.springframework.stereotype.Component;

@Component
public class UpdateCustomerAdapter implements UpdateCustomerOutputPort {

    private final CustomerRepository customerRepository;
    private final CustomerEntityMapper customerEntityMapper;

    public UpdateCustomerAdapter(CustomerRepository customerRepository, CustomerEntityMapper customerEntityMapper) {
        this.customerRepository = customerRepository;
        this.customerEntityMapper = customerEntityMapper;
    }

    @Override
    public void update(Customer customer) {
        CustomerEntity customerEntity = customerEntityMapper.toEntity(customer);
        customerRepository.save(customerEntity);
    }
}
