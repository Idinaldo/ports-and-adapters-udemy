package br.com.bradesco.ior.hexagonal.application.core.usecases;

import br.com.bradesco.ior.hexagonal.application.core.domain.Address;
import br.com.bradesco.ior.hexagonal.application.core.domain.Customer;
import br.com.bradesco.ior.hexagonal.application.ports.in.InsertCustomerInputPort;
import br.com.bradesco.ior.hexagonal.application.ports.out.FindAddressByZipCodeOutputPort;
import br.com.bradesco.ior.hexagonal.application.ports.out.InsertCustomerOutputPort;

public class InsertCustomerUseCase implements InsertCustomerInputPort {

    private final FindAddressByZipCodeOutputPort findAddressByZipCodeOutputPort;
    private final InsertCustomerOutputPort insertCustomerOutputPort;

    public InsertCustomerUseCase(FindAddressByZipCodeOutputPort findAddressByZipCodeOutputPort, InsertCustomerOutputPort insertCustomerOutputPort) {
        this.findAddressByZipCodeOutputPort = findAddressByZipCodeOutputPort;
        this.insertCustomerOutputPort = insertCustomerOutputPort;
    }

    @Override
    public void insert(Customer customer, String zipCode) {
        Address address = findAddressByZipCodeOutputPort.find(zipCode);
        customer.setAddress(address);
        insertCustomerOutputPort.insert(customer);
    }
}
