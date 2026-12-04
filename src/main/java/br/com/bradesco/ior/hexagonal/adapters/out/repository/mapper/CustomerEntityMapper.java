package br.com.bradesco.ior.hexagonal.adapters.out.repository.mapper;

import br.com.bradesco.ior.hexagonal.adapters.out.repository.entity.CustomerEntity;
import br.com.bradesco.ior.hexagonal.application.core.domain.Customer;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CustomerEntityMapper {
    CustomerEntity toEntity(Customer customer);
    Customer toDomain(CustomerEntity customerEntity);
}
