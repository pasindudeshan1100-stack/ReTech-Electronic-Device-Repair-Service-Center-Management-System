package Controller;

import Scene.SceneManager;
import Service.Impl.RepairPartsAllocationServiceImpl;
import Service.RepairPartsAllocationService;
import dto.AllocatedPartsDTO;
import dto.RepairDTO;
import dto.SparePartsDTO;
import entity.AllocatedPartsEntity;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class RepairPartsAllocationController implements Initializable {

    RepairPartsAllocationService service=new RepairPartsAllocationServiceImpl();
    public ComboBox cmbRepairId;
    public TextField txtCustomer;
    public TextField txtDevice;
    public TextField txtRepairStatus;
    public ComboBox cmbPartId;
    public TextField txtPartName;
    public TextField txtAvailableQuantity;
    public TextField txtUnitPrice;
    public TextField txtAllocateQuantity;
    public TableView<AllocatedPartsDTO> tblAllocatedParts;
    public TableColumn<AllocatedPartsDTO,String> colPartId;
    public TableColumn<AllocatedPartsDTO,String> colPartName;
    public TableColumn<AllocatedPartsDTO,Integer> colQuantity;
    public TableColumn<AllocatedPartsDTO,Double> colUnitPrice;
    public TableColumn<AllocatedPartsDTO,Double> colTotal;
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
        String RepairId= cmbRepairId.getValue().toString();

        if (RepairId.isEmpty()){
            showAlert(Alert.AlertType.WARNING,
                    "Please enter Customer ID!");
            return;
        }
        RepairDTO repairDTO=service.searchRepairDetails(RepairId);

        if (repairDTO != null){
            txtCustomer.setText(repairDTO.getCustomerName());
            txtDevice.setText(repairDTO.getDeviceType());
            txtRepairStatus.setText(repairDTO.getStatus());

        }else {
            showAlert(Alert.AlertType.WARNING,
                    "Customer not found!");

        }
    }

    private void showAlert(Alert.AlertType alertType, String s) {
        Alert alert = new Alert(alertType);
        alert.setHeaderText(null);
        alert.setContentText(s);
        alert.showAndWait();
    }

    public void addPart(ActionEvent actionEvent) {

        AllocatedPartsDTO allocatedPartsDTO = new AllocatedPartsDTO();

        allocatedPartsDTO.setRepairId(String.valueOf(cmbRepairId.getValue()));
        allocatedPartsDTO.setPartId(String.valueOf(cmbPartId.getValue()));
        allocatedPartsDTO.setPartName(txtPartName.getText().trim());

        int quantity = Integer.parseInt(txtAllocateQuantity.getText());
        double unitPrice = Double.parseDouble(txtUnitPrice.getText());

        double total = quantity * unitPrice;

        allocatedPartsDTO.setQuantity(quantity);
        allocatedPartsDTO.setUnitPrice(unitPrice);
        allocatedPartsDTO.setTotal(total);

        boolean isAdded = service.addAllocatedParts(allocatedPartsDTO);

        if (isAdded) {

            new Alert(Alert.AlertType.INFORMATION,
                    "Spare Part Added Successfully!").show();

            tblAllocatedParts.getItems().addAll(allocatedPartsDTO);

            cmbPartId.setValue(null);
            txtPartName.clear();
            txtAvailableQuantity.clear();
            txtUnitPrice.clear();
            txtAllocateQuantity.clear();

        } else {
            new Alert(Alert.AlertType.ERROR,
                    "Failed to add Spare Part").show();
        }
    }

    public void removePart(ActionEvent actionEvent) {
    }

    public void clearFields(ActionEvent actionEvent) {
    }

    public void allocateParts(ActionEvent actionEvent) {



    }

    public void logout(ActionEvent actionEvent) {
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        colPartId.setCellValueFactory(new PropertyValueFactory<>("partId"));
        colPartName.setCellValueFactory(new PropertyValueFactory<>("partName"));
        colQuantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        colUnitPrice.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));
        colTotal.setCellValueFactory(new PropertyValueFactory<>("total"));
        getRepairId();
        getSparePartsId();

   }

    public  void getRepairId(){
        cmbRepairId.getItems().clear();
        List<String> getRepair=service.getRepairId();
        cmbRepairId.getItems().addAll(getRepair);
    }

    public void loadSparePartsDetails(ActionEvent actionEvent) {
        String partid= String.valueOf(cmbPartId.getValue());
        SparePartsDTO sparePartsDTO=service.searchPartsDetails(partid);
        if (sparePartsDTO != null){
           txtPartName.setText(sparePartsDTO.getPartName());
           txtAvailableQuantity.setText(String.valueOf(sparePartsDTO.getStockQuantity()));
           txtUnitPrice.setText(String.valueOf(sparePartsDTO.getUnitPrice()));

        }else {
            showAlert(Alert.AlertType.WARNING,
                    "Spare Part not found!");

        }

    }
    public void getSparePartsId(){
        cmbPartId.getItems().clear();
        List<String> getPart=service.getSparePartId();
        cmbPartId.getItems().addAll(getPart);

    }
    private  void loadAllocatedPartsDetails(){
        List<AllocatedPartsDTO> allocatedPartsList=service.getAllocatedPartsDetails();
        tblAllocatedParts.getItems().addAll(allocatedPartsList);
    }
}
