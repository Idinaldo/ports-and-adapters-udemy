package br.com.bradesco.ior.hexagonal.adapters.out.client.mapper;

import br.com.bradesco.ior.hexagonal.adapters.out.client.response.AddressResponse;
import br.com.bradesco.ior.hexagonal.application.core.domain.Address;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AddressResponseMapper {
    Address toDomain(AddressResponse addressResponse);
}
