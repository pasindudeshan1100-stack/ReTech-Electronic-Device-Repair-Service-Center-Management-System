package Controller;

import Scene.SceneManager;
import javafx.event.ActionEvent;
import javafx.scene.control.*;

public class RepairPartsAllocationController {

    public ComboBox cmbRepairId;
    public TextField txtCustomer;
    public TextField txtDevice;
    public TextField txtRepairStatus;
    public ComboBox cmbPartId;
    public TextField txtPartName;
    public TextField txtAvailableQuantity;
    public TextField txtUnitPrice;
    public TextField txtAllocateQuantity;
    public TableView tblAllocatedParts;
    public TableColumn colPartId;
    public TableColumn colPartName;
    public TableColumn colQuantity;
    public TableColumn colUnitPrice;
    public TableColumn colTotal;
    public Label lblTotalAmount;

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


    public void loadRepair(ActionEvent actionEvent) {
    }

    public void addPart(ActionEvent actionEvent) {
    }

    public void removePart(ActionEvent actionEvent) {
    }

    public void clearFields(ActionEvent actionEvent) {
    }

    public void allocateParts(ActionEvent actionEvent) {
    }

    public void logout(ActionEvent actionEvent) {
    }
}
