package Controller;

import Scene.SceneManager;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.input.KeyEvent;

import java.net.URL;
import java.util.ResourceBundle;

public class PaymentController implements Initializable {

    public ComboBox cmbRepairId;
    public TextField txtCustomer;
    public TextField txtDevice;
    public TextField txtInvoiceId;
    public Label lblInvoiceDate;
    public Label lblPartsTotal;
    public TableView tblInvoiceParts;
    public TableColumn colPartId;
    public TableColumn colPartName;
    public TableColumn colQuantity;
    public TableColumn colUnitPrice;
    public TableColumn colLineTotal;
    public TextField txtAmountPaid;
    public ComboBox cmbPaymentMethod;
    public TextField txtChange;
    public Label lblPaymentMessage;
    public Label lblSummaryParts;
    public TextField txtServiceCharge;
    public Label txtGrandTotal;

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

    public void loadRepair(ActionEvent actionEvent) {
        String repairId=cmbRepairId.getValue().toString();
        if (repairId.isEmpty()){

        }
    }

    public void calculateChange(ActionEvent actionEvent) {
    }

    public void calculateTotal(ActionEvent actionEvent) {
    }

    public void clearFields(ActionEvent actionEvent) {
    }

    public void saveInvoice(ActionEvent actionEvent) {
    }

    public void printInvoice(ActionEvent actionEvent) {
    }

    public void exportPDF(ActionEvent actionEvent) {
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }
}
