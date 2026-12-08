package Controller;

import Scene.SceneManager;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.input.KeyEvent;

public class CustomerManagementController {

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
    }

    public void addCustomer(ActionEvent actionEvent) {
    }

    public void clearFields(ActionEvent actionEvent) {
    }

    public void searchCustomers(KeyEvent keyEvent) {
    }

    public void btnLogoutOnAction(ActionEvent actionEvent) {

    }
}
