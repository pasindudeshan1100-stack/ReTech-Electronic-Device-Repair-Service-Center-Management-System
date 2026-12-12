package Controller;

import Scene.SceneManager;
import Service.Impl.SparePartsServiceImpl;
import Service.SparePartsService;
import dto.SparePartsDTO;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class SparePartsManagementController implements Initializable {

    SparePartsService service=new SparePartsServiceImpl();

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
        String id=service.generateId();
        txtPartId.setText(id);
    }

    public void clearFields(ActionEvent actionEvent) {
        txtPartId.clear();
        txtPartName.clear();
        txtCompatibleDevice.clear();
        txtMinmiumStock.clear();
        txtStockQuantity.clear();
        txtUnitPrice.clear();
        cmbCategory.setValue(null);
    }

    public void restockPart(ActionEvent actionEvent) {
    }

    public void addPart(ActionEvent actionEvent) {

        if (txtPartId.getText().isBlank()||
             txtPartName.getText().isBlank()||
             txtMinmiumStock.getText().isBlank()||
             txtUnitPrice.getText().isBlank()||
             txtStockQuantity.getText().isBlank()||
             txtCompatibleDevice.getText().isBlank()||
             cmbCategory.getValue()==null
        ){
            new Alert(
                    Alert.AlertType.WARNING,
                    "Please fill all fields!"
            ).showAndWait();

            return;
        }
        SparePartsDTO sparePartsDTO=new SparePartsDTO();
        sparePartsDTO.setPartId(txtPartId.getText().trim());
        sparePartsDTO.setPartName(txtPartName.getText().trim());
        sparePartsDTO.setCategory(String.valueOf(cmbCategory.getValue()));
        sparePartsDTO.setStockQuantity(txtStockQuantity.getText().trim());
        sparePartsDTO.setCompatibleDevice(txtCompatibleDevice.getText().trim());
        sparePartsDTO.setMinimumStockLevel(txtMinmiumStock.getText().trim());
        sparePartsDTO.setUnitPrice(txtUnitPrice.getText().trim());
        boolean isAdded=service.addSpareParts(sparePartsDTO);
        if (isAdded){
            new Alert(Alert.AlertType.INFORMATION,"New SparePart added Successfully!").showAndWait();
        }else {
            new Alert(Alert.AlertType.ERROR,"Failed to add SparePart").showAndWait();
        }

        txtPartId.clear();
        txtPartName.clear();
        txtCompatibleDevice.clear();
        txtMinmiumStock.clear();
        txtStockQuantity.clear();
        txtUnitPrice.clear();
        cmbCategory.setValue(null);
    }

    public void searchPart(ActionEvent actionEvent) {
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        getCategory();
    }
    public void getCategory(){

        cmbCategory.getItems().clear();
        List<String> category=service.getAllCategory();
        cmbCategory.getItems().addAll(category);

    }
}
