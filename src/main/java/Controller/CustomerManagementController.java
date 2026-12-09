package Controller;

import Scene.SceneManager;
import Service.CustomerService;
import Service.Impl.CustomerServiceImpl;
import dto.CustomerDTO;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.input.KeyEvent;

public class CustomerManagementController {

    CustomerService service=new CustomerServiceImpl();

    public TextField txtCustomerId;
    public TextField txtFullName;
    public TextField txtEmail;
    public TextField txtPhone;
    public TextArea txtAddress;
    public TextField txtSearch;
    public TableView tblCustomers;
    public TableColumn colCustomerId;
    public TableColumn colFullName;
    public TableColumn colEmail;
    public TableColumn colPhone;
    public TableColumn colAddress;
    public TableColumn colAction;
    public Label lblCustomerCount;

    public void dashboardOnAction(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/MainDashboard.fxml");
    }

    public void customerOnAction(ActionEvent actionEvent){
        SceneManager.switchPage("/view/CustomerManagement.fxml");
    }

    public void deviceIntakeOnAction(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/RepairRegistration.fxml");
    }

    public void repairManagementOnAction(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/RepairManagement.fxml");
    }

    public void sparePartsOnAction(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/SparePartsManagement.fxml");
    }

    public void partsAllocationOnAction(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/RepairPartsAllocation.fxml");
    }

    public void PayementOnAction(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/Payement.fxml");
    }

    public void repairHistoryOnAction(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/RepairHistory.fxml");
    }

    public void reportsOnAction(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/Reports.fxml");
    }


    public void generateCustomerId(ActionEvent actionEvent) {

        String id=service.generateCustomerId();
        txtCustomerId.setText(id);
    }

    public void addCustomer(ActionEvent actionEvent) {

        if (txtCustomerId.getText().isBlank()||
            txtEmail.getText().isBlank()||
            txtFullName.getText().isBlank()||
            txtPhone.getText().isBlank()||
            txtAddress.getText().isBlank()){

            new Alert(
                    Alert.AlertType.WARNING,
                    "Please fill all fields!"
            ).showAndWait();

            return;
        }
        CustomerDTO customerDTO=new CustomerDTO();
        customerDTO.setCustomerId((txtCustomerId.getText()));
        customerDTO.setName(txtFullName.getText().trim());
        customerDTO.setEmail(txtEmail.getText().trim());
        customerDTO.setAdress(txtAddress.getText().trim());
        customerDTO.setPhoneNumber(txtPhone.getText().trim());
        boolean isAdded=service.addCustomer(customerDTO);
        if (isAdded){
            new Alert(Alert.AlertType.WARNING, "New Customer added Successfully!").showAndWait();
        }else {
            new Alert(Alert.AlertType.WARNING, "Failed to add Customer").showAndWait();

        }

        txtCustomerId.clear();
        txtFullName.clear();
        txtEmail.clear();
        txtPhone.clear();
        txtAddress.clear();
    }

    public void clearFields(ActionEvent actionEvent) {
        txtCustomerId.clear();
        txtFullName.clear();
        txtEmail.clear();
        txtPhone.clear();
        txtAddress.clear();
    }

    public void searchCustomers(KeyEvent keyEvent) {
    }

    public void btnLogoutOnAction(ActionEvent actionEvent) {

    }
}
