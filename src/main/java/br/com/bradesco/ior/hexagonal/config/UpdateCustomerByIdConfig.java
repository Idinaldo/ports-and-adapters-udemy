package br.com.bradesco.ior.hexagonal.config;

import br.com.bradesco.ior.hexagonal.adapters.out.FindAddressByZipCodeAdapter;
import br.com.bradesco.ior.hexagonal.adapters.out.UpdateCustomerAdapter;
import br.com.bradesco.ior.hexagonal.application.core.usecases.FindCustomerByIdUseCase;
import br.com.bradesco.ior.hexagonal.application.core.usecases.UpdateCustomerUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UpdateCustomerByIdConfig {

    @Bean
    public UpdateCustomerUseCase updateCustomerUseCase(
            FindCustomerByIdUseCase findCustomerByIdUseCase,
            FindAddressByZipCodeAdapter findAddressByZipCodeAdapter,
            UpdateCustomerAdapter updateCustomerAdapter) {

        return new UpdateCustomerUseCase(findCustomerByIdUseCase, findAddressByZipCodeAdapter, updateCustomerAdapter);
    }
}
