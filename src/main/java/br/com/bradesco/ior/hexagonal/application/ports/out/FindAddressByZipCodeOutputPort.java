package br.com.bradesco.ior.hexagonal.application.ports.out;

import br.com.bradesco.ior.hexagonal.application.core.domain.Address;

public interface FindAddressByZipCodeOutputPort {
    Address find(String zipCode);
}
