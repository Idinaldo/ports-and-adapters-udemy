package br.com.bradesco.ior.hexagonal.adapters.out.repository.entity;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "customers")
public class CustomerEntity {

    @Id
    private String id;

    @NotBlank
    private String name;

    @NotNull
    private AddressEntity address;

    @NotBlank
    private String cpf;

    @NotNull
    private Boolean isValidCpf;
}
