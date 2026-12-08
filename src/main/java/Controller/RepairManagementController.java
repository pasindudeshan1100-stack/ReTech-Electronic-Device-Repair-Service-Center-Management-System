package Controller;

import Scene.SceneManager;
import javafx.event.ActionEvent;
import javafx.scene.control.*;

public class RepairManagementController {
    public TextField txtSearch;
    public ComboBox cmbStatusFilter;
    public TableView tblRepairs;
    public TableColumn colRepairId;
    public TableColumn colCustomer;
    public TableColumn colDevice;
    public TableColumn colTechnician;
    public TableColumn colReceivedDate;
    public TableColumn colEstimatedDate;
    public TableColumn colStatus;
    public TextField txtRepairId;
    public TextField txtCustomer;
    public TextField txtDevice;
    public TextField txtTechnician;
    public TextArea txtDiagnosis;
    public TextArea txtTechnicianNotes;
    public TextField txtServiceCharge;
    public ComboBox cmbRepairStatus;

    public void goDashboard(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/MainDashboard.fxml");
    }

    public void goCustomers(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/CustomerManagement.fxml");
    }

    public void goDeviceIntake(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/RepairRegistration.fxml");
    }

    public void goRepairManagement(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/RepairManagement.fxml");
    }

    public void goSpareParts(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/SparePartsManagement.fxml");
    }

    public void goPartsAllocation(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/RepairPartsAllocation.fxml");
    }

    public void goInvoicePayment(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/Payement.fxml");
    }

    public void goRepairHistory(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/RepairHistory.fxml");
    }

    public void goReports(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/Reports.fxml");
    }

    public void searchRepair(ActionEvent actionEvent) {
    }

    public void clearSearch(ActionEvent actionEvent) {
    }

    public void clearDetails(ActionEvent actionEvent) {
    }

    public void updateRepair(ActionEvent actionEvent) {
    }

    public void logout(ActionEvent actionEvent) {
    }
}
