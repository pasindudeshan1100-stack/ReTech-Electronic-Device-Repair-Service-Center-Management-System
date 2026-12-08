package Controller;

import Scene.SceneManager;
import javafx.event.ActionEvent;
import javafx.scene.control.*;

public class RepairHistoryController {

    public TextField txtSearch;
    public DatePicker dpFromDate;
    public DatePicker dpToDate;
    public ComboBox cmbStatus;
    public Label lblRecordCount;
    public TableView tblRepairHistory;
    public TableColumn colRepairId;
    public TableColumn colDevice;
    public TableColumn colCustomer;
    public TableColumn colReceivedDate;
    public TableColumn colCompletedDate;
    public TableColumn colFinalStatus;
    public TableColumn colInvoiceTotal;
    public TextField txtRepairId;
    public TextField txtCustomer;
    public TextField txtDevice;
    public TextField txtTechnician;
    public TextField txtReportedFault;
    public TextField txtDiagnosis;
    public TextField txtFinalStatus;
    public TextField txtInvoiceTotal;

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
    public void logOutOnAction(ActionEvent actionEvent) {
    }

    public void resetFilters(ActionEvent actionEvent) {
    }

    public void searchRecords(ActionEvent actionEvent) {
    }

    public void viewAllocatedParts(ActionEvent actionEvent) {
    }

    public void viewSavedInvoice(ActionEvent actionEvent) {

    }
}
