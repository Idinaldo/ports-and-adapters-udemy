package br.com.bradesco.ior.hexagonal.application.core.usecases;

import br.com.bradesco.ior.hexagonal.application.core.domain.Address;
import br.com.bradesco.ior.hexagonal.application.core.domain.Customer;
import br.com.bradesco.ior.hexagonal.application.ports.in.FindCustomerByIdInputPort;
import br.com.bradesco.ior.hexagonal.application.ports.in.UpdateCustomerInputPort;
import br.com.bradesco.ior.hexagonal.application.ports.out.FindAddressByZipCodeOutputPort;
import br.com.bradesco.ior.hexagonal.application.ports.out.UpdateCustomerOutputPort;

public class UpdateCustomerUseCase implements UpdateCustomerInputPort {

    private final FindCustomerByIdInputPort findCustomerByIdInputPort;
    private final FindAddressByZipCodeOutputPort findAddressByZipCodeOutputPort;
    private final UpdateCustomerOutputPort updateCustomerOutputPort;

    public UpdateCustomerUseCase(FindCustomerByIdInputPort findCustomerByIdInputPort, FindAddressByZipCodeOutputPort findAddressByZipCodeOutputPort, UpdateCustomerOutputPort updateCustomerOutputPort) {
        this.findCustomerByIdInputPort = findCustomerByIdInputPort;
        this.findAddressByZipCodeOutputPort = findAddressByZipCodeOutputPort;
        this.updateCustomerOutputPort = updateCustomerOutputPort;
    }

    @Override
    public void update(Customer customer, String zipCode) {
        findCustomerByIdInputPort.find(customer.getId());
        Address address = findAddressByZipCodeOutputPort.find(zipCode);
        customer.setAddress(address);
        updateCustomerOutputPort.update(customer);
    }
}
