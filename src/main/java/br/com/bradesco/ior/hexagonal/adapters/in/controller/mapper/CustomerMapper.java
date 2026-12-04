package br.com.bradesco.ior.hexagonal.adapters.in.controller.mapper;

import br.com.bradesco.ior.hexagonal.adapters.in.controller.request.CustomerRequest;
import br.com.bradesco.ior.hexagonal.adapters.in.controller.response.CustomerResponse;
import br.com.bradesco.ior.hexagonal.application.core.domain.Customer;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CustomerMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "validCpf", ignore = true)
    @Mapping(target = "address", ignore = true)
    Customer toDomain(CustomerRequest customerRequest);

    CustomerResponse toResponse(Customer customer);
}
