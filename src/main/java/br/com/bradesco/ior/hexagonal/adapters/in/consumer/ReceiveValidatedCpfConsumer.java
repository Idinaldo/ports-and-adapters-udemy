package br.com.bradesco.ior.hexagonal.adapters.in.consumer;

import br.com.bradesco.ior.hexagonal.adapters.in.consumer.mapper.CustomerMessageMapper;
import br.com.bradesco.ior.hexagonal.adapters.in.consumer.message.CustomerMessage;
import br.com.bradesco.ior.hexagonal.application.core.domain.Customer;
import br.com.bradesco.ior.hexagonal.application.ports.in.UpdateCustomerInputPort;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class ReceiveValidatedCpfConsumer {

    private final UpdateCustomerInputPort updateCustomerInputPort;
    private final CustomerMessageMapper customerMessageMapper;

    public ReceiveValidatedCpfConsumer(UpdateCustomerInputPort updateCustomerInputPort, CustomerMessageMapper customerMessageMapper) {
        this.updateCustomerInputPort = updateCustomerInputPort;
        this.customerMessageMapper = customerMessageMapper;
    }

    @KafkaListener(topics = "tp-cpf-validated", groupId = "ior")
    public void receive(CustomerMessage customerMessage) {
        Customer customer = customerMessageMapper.toDomain(customerMessage);
        updateCustomerInputPort.update(customer, customerMessage.getZipCode());
    }
}
