package br.com.bradesco.ior.hexagonal.adapters.out.repository.entity;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AddressEntity {

    @NotBlank
    private String street;

    @NotBlank
    private String city;

    @NotBlank
    private String state;
}
