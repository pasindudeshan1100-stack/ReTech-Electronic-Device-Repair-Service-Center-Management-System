package Controller;

import Scene.SceneManager;
import Service.Impl.RepairRegistrationServiceImpl;
import Service.RepairRegistrationService;
import dto.RepairDTO;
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
        txtRepairId.clear();
        txtModel.clear();
        txtBrand.clear();
        txtSerialNumber.clear();
        txtEstimatedCharge.clear();
        txtReportedFault.clear();
        cmbDeviceType.getSelectionModel().clearSelection();
        cmbDeviceType.getEditor().clear();

        cmbCustomer.getSelectionModel().clearSelection();
        cmbCustomer.getEditor().clear();

        cmbTechnician.getSelectionModel().clearSelection();
        cmbTechnician.getEditor().clear();
        dpEstimatedCompletion.setValue(null);
        dpReceivedDate.setValue(null);
    }

    public void registerRepair(ActionEvent actionEvent) {

        if (txtRepairId.getText().trim().isBlank()
                || cmbCustomer.getValue() == null
                || cmbDeviceType.getValue() == null
                || txtBrand.getText().trim().isBlank()
                || txtModel.getText().trim().isBlank()
                || dpReceivedDate.getValue() == null
                || txtReportedFault.getText().trim().isBlank()
                || dpEstimatedCompletion.getValue() == null
                || txtSerialNumber.getText().trim().isBlank()
                || txtEstimatedCharge.getText().trim().isBlank()
                || cmbTechnician.getValue() == null) {

            new Alert(
                    Alert.AlertType.WARNING,
                    "Please fill all fields!"
            ).showAndWait();

            return;
        }

        RepairDTO repairDTO=new RepairDTO();
        repairDTO.setRepairId(txtRepairId.getText().trim());
        repairDTO.setCustomerName(String.valueOf(cmbCustomer.getValue()));
        repairDTO.setDeviceType(String.valueOf(cmbDeviceType.getValue()));
        repairDTO.setBrand(txtBrand.getText().trim());
        repairDTO.setModel(txtModel.getText().trim());
        repairDTO.setInitialStatus(lblStatus.getText().trim());
        repairDTO.setReceivedDate(dpReceivedDate.getValue());
        repairDTO.setReportedFault(txtReportedFault.getText().trim());
        repairDTO.setEstimatedCompletionDate(dpEstimatedCompletion.getValue());
        repairDTO.setSerialNumber(txtSerialNumber.getText().trim());
        repairDTO.setSeviceCharge(Double.valueOf(txtEstimatedCharge.getText().trim()));
        repairDTO.setTechnician(String.valueOf(cmbTechnician.getValue()));

        boolean isAdded=service.addRepair(repairDTO);

        if (isAdded){
            showSuccessAlert("The repair has been registered successfully.");
        }else {
            showErrorAlert("The repair could not be registered. Please check the entered details and try again.");
        }

        txtRepairId.clear();
        txtBrand.clear();
        txtModel.clear();
        txtSerialNumber.clear();
        txtEstimatedCharge.clear();
        txtReportedFault.clear();
        cmbDeviceType.getSelectionModel().clearSelection();
        cmbDeviceType.getEditor().clear();

        cmbCustomer.getSelectionModel().clearSelection();
        cmbCustomer.getEditor().clear();

        cmbTechnician.getSelectionModel().clearSelection();
        cmbTechnician.getEditor().clear();
        dpEstimatedCompletion.setValue(null);
        dpReceivedDate.setValue(null);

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
        getTechnicianNames();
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
    public  void getTechnicianNames(){
        cmbTechnician.getItems().clear();
        List<String>getTechnician=service.getTechnicianNames();

        cmbTechnician.getItems().addAll(getTechnician);
    }

    private void showSuccessAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Success");
        alert.setHeaderText("Repair Registered Successfully!");
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void showErrorAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText("Repair Registration Failed!");
        alert.setContentText(message);
        alert.showAndWait();
    }
}
