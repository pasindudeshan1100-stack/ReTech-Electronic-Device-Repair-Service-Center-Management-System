package Controller;

import Scene.SceneManager;
import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class RepairRegistrationController {

    public TextField txtRepairId;
    public DatePicker dpReceivedDate;
    public ComboBox cmbCustomer;
    public ComboBox cmbDeviceType;
    public TextField txtBrand;
    public TextField txtModel;
    public TextField txtSerialNumber;
    public TextArea txtReportedFault;
    public ComboBox cmbTechnician;
    public DatePicker dpEstimatedCompletion;
    public TextField txtEstimatedCharge;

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

    public void clearFields(ActionEvent actionEvent) {
    }

    public void registerRepair(ActionEvent actionEvent) {

    }


}
