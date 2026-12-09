package Service.Impl;

import Repository.CustomerRepository;
import Service.CustomerService;
import dto.CustomerDTO;

public class CustomerServiceImpl implements CustomerService {

    CustomerRepository customerRepository=new CustomerRepository();

    @Override
    public boolean addCustomer(CustomerDTO customerDTO) {
        return customerRepository.addCustomer(customerDTO);
    }

    @Override
    public String generateCustomerId() {
        int lastNumber= customerRepository.getLastCustomerNumber();

        return String.format("C%03d",lastNumber+1);
    }



}
