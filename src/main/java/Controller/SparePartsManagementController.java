package Controller;

import Scene.SceneManager;
import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class SparePartsManagementController {

    public TextField txtPartId;
    public TextField txtPartName;
    public ComboBox cmbCategory;
    public TextField txtCompatibleDevice;
    public TextField txtUnitPrice;
    public TextField txtStockQuantity;
    public TextField txtMinmiumStock;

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

    public void logout(ActionEvent actionEvent) {
    }
    public TableView tblSpareParts;

    public void initialize(){
        
        tblSpareParts.setColumnResizePolicy(
                TableView.UNCONSTRAINED_RESIZE_POLICY
        );
    }

    public void generatePartId(ActionEvent actionEvent) {
    }

    public void clearFields(ActionEvent actionEvent) {
    }

    public void restockPart(ActionEvent actionEvent) {
    }

    public void addPart(ActionEvent actionEvent) {

    }

    public void searchPart(ActionEvent actionEvent) {
    }
}
