package br.com.bradesco.ior.hexagonal.config;

import br.com.bradesco.ior.hexagonal.adapters.out.DeleteCustomerByIdAdapter;
import br.com.bradesco.ior.hexagonal.application.core.usecases.DeleteCustomerByIdUseCase;
import br.com.bradesco.ior.hexagonal.application.core.usecases.FindCustomerByIdUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DeleteCustomerByIdConfig {

    @Bean
    public DeleteCustomerByIdUseCase deleteCustomerByIdUseCase(
            FindCustomerByIdUseCase findCustomerByIdUseCase,
            DeleteCustomerByIdAdapter deleteCustomerByIdAdapter
    ) {
        return new DeleteCustomerByIdUseCase(findCustomerByIdUseCase, deleteCustomerByIdAdapter);
    }
}
