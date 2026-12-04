package br.com.bradesco.ior.hexagonal.adapters.out;

import br.com.bradesco.ior.hexagonal.adapters.out.repository.CustomerRepository;
import br.com.bradesco.ior.hexagonal.adapters.out.repository.entity.CustomerEntity;
import br.com.bradesco.ior.hexagonal.adapters.out.repository.mapper.CustomerEntityMapper;
import br.com.bradesco.ior.hexagonal.application.core.domain.Customer;
import br.com.bradesco.ior.hexagonal.application.ports.out.InsertCustomerOutputPort;
import org.springframework.stereotype.Component;

@Component
public class InsertCustomerAdapter implements InsertCustomerOutputPort {

    private final CustomerRepository customerRepository;
    private final CustomerEntityMapper customerEntityMapper;

    public InsertCustomerAdapter(CustomerRepository customerRepository, CustomerEntityMapper customerEntityMapper) {
        this.customerRepository = customerRepository;
        this.customerEntityMapper = customerEntityMapper;
    }

    @Override
    public void insert(Customer customer) {
        CustomerEntity customerEntity = customerEntityMapper.toEntity(customer);
        customerRepository.insert(customerEntity);
    }
}
