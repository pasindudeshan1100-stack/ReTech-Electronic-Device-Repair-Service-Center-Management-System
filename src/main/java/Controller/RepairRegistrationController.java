package Controller;

import Scene.SceneManager;
import Service.Impl.RepairRegistrationServiceImpl;
import Service.RepairRegistrationService;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.*;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class RepairRegistrationController implements Initializable {

    RepairRegistrationService service=new RepairRegistrationServiceImpl();

    public TextField txtRepairId;
    public DatePicker dpReceivedDate;
    public ComboBox cmbCustomer;
    public ComboBox cmbDeviceType;
    public TextField txtBrand;
    public TextField txtModel;
    public TextField txtSerialNumber;
    public Label lblStatus;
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

    public  void genarateId(){
        String id=service.generateRepairId();
        txtRepairId.setText(id);
    }
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        genarateId();
        getDeviceTypes();
        getCustomerNames();
    }

    public void getDeviceTypes(){

        cmbDeviceType.getItems().clear();
        List<String> deviceTypes=service.getAllDeviceTypes();
        cmbDeviceType.getItems().addAll(deviceTypes);

    }

    public  void getCustomerNames(){
        cmbCustomer.getItems().clear();
        List<String> getCustomers=service.getAllCustomers();
        cmbCustomer.getItems().addAll(getCustomers);


    }
}
