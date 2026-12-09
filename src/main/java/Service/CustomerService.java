package Service;

import dto.CustomerDTO;

public interface CustomerService {

    boolean addCustomer(CustomerDTO customerDTO);
    String generateCustomerId();
}
