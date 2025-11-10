package com.logic.ems_Backend.customer;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


import java.util.Optional;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    public Page<Customer> listAll(int pageNumber,int pageSize) {
        return  customerRepository.findAll(PageRequest.of(pageNumber,pageSize));
    }

    public Page<Customer> searchCustomers( String filter,String firstName, String lastName, Integer age, String contactNumber,Pageable pageable){
        if ((filter == null || filter.isEmpty()) &&
                (firstName == null || firstName.isEmpty()) &&
                (lastName == null || lastName.isEmpty()) &&
                age == null &&
                (contactNumber == null || contactNumber.isEmpty())) {
            return listAll(pageable.getPageNumber(), pageable.getPageSize());
        }
        return customerRepository.searchCustomers(filter,firstName,lastName,age,contactNumber,pageable);
    }

    public void save(Customer customer) {
        customerRepository.save(customer);
    }

    public Customer get(Integer id) throws CustomerNotFoundException {
        Optional<Customer> result = customerRepository.findById(id);
        if (result.isPresent()) {
            return result.get();
        }
        throw new CustomerNotFoundException("Could not find any customer with ID: " + id);
    }

    public void delete(Integer id) throws CustomerNotFoundException {
        Long count = customerRepository.countById(id);
        if (count == null || count == 0) {
            throw new CustomerNotFoundException("Could not find any customer with ID: " + id);
        }
        customerRepository.deleteById(id);
    }

}




