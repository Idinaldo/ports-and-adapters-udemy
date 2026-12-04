package br.com.bradesco.ior.hexagonal.adapters.out.client;

import br.com.bradesco.ior.hexagonal.adapters.out.client.response.AddressResponse;
import br.com.bradesco.ior.hexagonal.application.core.domain.Address;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name="FindAddressByZipCodeClient",
        url = "${ior.client.address.url}"
)
public interface FindAddressByZipCodeClient {

    @GetMapping("/{zipCode}")
    AddressResponse find(@PathVariable String zipCode);
}
