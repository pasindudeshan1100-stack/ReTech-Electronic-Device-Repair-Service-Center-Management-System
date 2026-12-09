package Service.Impl;

import Repository.CustomerRepository;
import Service.CustomerService;
import dto.CustomerDTO;
import entity.CustomerEntity;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.util.ArrayList;
import java.util.List;

public class CustomerServiceImpl implements CustomerService {

    CustomerEntity customerEntity=new CustomerEntity();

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

    @Override
    public List<CustomerDTO> getAllCustomers() {
        List<CustomerEntity> entities=customerRepository.getCustomerDetails();
        ArrayList<CustomerDTO> customerList=new ArrayList<>();
        entities.forEach(customerEntity -> {
            CustomerDTO customerDTO = new CustomerDTO();
            customerDTO.setCustomerId(customerEntity.getCustomerId());
            customerDTO.setName(customerEntity.getName());
            customerDTO.setEmail(customerEntity.getEmail());
            customerDTO.setPhoneNumber(customerEntity.getPhoneNumber());
            customerDTO.setAdress(customerEntity.getAdress());

            customerList.add(customerDTO);
        });
        return customerList;
    }




}
