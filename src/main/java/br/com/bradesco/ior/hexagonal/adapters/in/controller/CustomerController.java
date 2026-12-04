package br.com.bradesco.ior.hexagonal.adapters.in.controller;

import br.com.bradesco.ior.hexagonal.adapters.in.controller.mapper.CustomerMapper;
import br.com.bradesco.ior.hexagonal.adapters.in.controller.request.CustomerRequest;
import br.com.bradesco.ior.hexagonal.adapters.in.controller.response.CustomerResponse;
import br.com.bradesco.ior.hexagonal.application.core.domain.Customer;
import br.com.bradesco.ior.hexagonal.application.ports.in.DeleteCustomerByIdInputPort;
import br.com.bradesco.ior.hexagonal.application.ports.in.FindCustomerByIdInputPort;
import br.com.bradesco.ior.hexagonal.application.ports.in.InsertCustomerInputPort;
import br.com.bradesco.ior.hexagonal.application.ports.in.UpdateCustomerInputPort;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    private final InsertCustomerInputPort insertCustomerInputPort;
    private final CustomerMapper customerMapper;
    private final FindCustomerByIdInputPort findCustomerByIdInputPort;
    private final UpdateCustomerInputPort updateCustomerInputPort;
    private final DeleteCustomerByIdInputPort deleteCustomerByIdInputPort;

    public CustomerController(InsertCustomerInputPort insertCustomerInputPort, CustomerMapper customerMapper, FindCustomerByIdInputPort findCustomerByIdInputPort, UpdateCustomerInputPort updateCustomerInputPort, DeleteCustomerByIdInputPort deleteCustomerByIdInputPort) {
        this.insertCustomerInputPort = insertCustomerInputPort;
        this.customerMapper = customerMapper;
        this.findCustomerByIdInputPort = findCustomerByIdInputPort;
        this.updateCustomerInputPort = updateCustomerInputPort;
        this.deleteCustomerByIdInputPort = deleteCustomerByIdInputPort;
    }

    @PostMapping
    public ResponseEntity<Void> insert(@RequestBody @Valid CustomerRequest customerRequest) {
        Customer customer = customerMapper.toDomain(customerRequest);
        insertCustomerInputPort.insert(customer, customerRequest.getZipCode());
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponse> findById(@PathVariable String id) {
        Customer customer = findCustomerByIdInputPort.find(id);
        return ResponseEntity.ok().body(customerMapper.toResponse(customer));
    }


    @PutMapping("/{id}")
    public ResponseEntity<Void> update(@PathVariable String id, @RequestBody CustomerRequest customerRequest) {
        Customer customer = customerMapper.toDomain(customerRequest);
        customer.setId(id);
        updateCustomerInputPort.update(customer, customerRequest.getZipCode());
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        deleteCustomerByIdInputPort.delete(id);
        return ResponseEntity.ok().build();
    }
}
