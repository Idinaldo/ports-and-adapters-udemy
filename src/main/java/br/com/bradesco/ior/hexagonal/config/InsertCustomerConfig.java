package br.com.bradesco.ior.hexagonal.config;

import br.com.bradesco.ior.hexagonal.adapters.out.FindAddressByZipCodeAdapter;
import br.com.bradesco.ior.hexagonal.adapters.out.InsertCustomerAdapter;
import br.com.bradesco.ior.hexagonal.application.core.usecases.InsertCustomerUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class InsertCustomerConfig {

    @Bean
    public InsertCustomerUseCase insertCustomerUseCase(
            FindAddressByZipCodeAdapter findAddressByZipCodeAdapter,
            InsertCustomerAdapter insertCustomerAdapter
        ) {
        return new InsertCustomerUseCase(findAddressByZipCodeAdapter, insertCustomerAdapter);
    }
}
