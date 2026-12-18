package Service;

import dto.CustomerDTO;

import java.util.List;

public interface CustomerService {

    boolean addCustomer(CustomerDTO customerDTO);
    String generateCustomerId();
    List<CustomerDTO> getAllCustomers();

}
