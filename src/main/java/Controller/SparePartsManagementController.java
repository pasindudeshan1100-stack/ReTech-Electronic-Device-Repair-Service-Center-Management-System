package Controller;

import Scene.SceneManager;
import Service.Impl.SparePartsServiceImpl;
import Service.SparePartsService;
import dto.RepairDTO;
import dto.SparePartsDTO;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;


public class SparePartsManagementController implements Initializable {

    public TableColumn<SparePartsDTO,String> colPartId;
    public TableColumn<SparePartsDTO,String> colPartName;
    public TableColumn<SparePartsDTO,String> colCategory;
    public TableColumn<SparePartsDTO,String> colDevice;
    public TableColumn<SparePartsDTO,Double> colUnitPrice;
    public TableColumn<SparePartsDTO,Integer> colQuantity;
    public TableColumn<SparePartsDTO,Integer> colMinStock;
    public TableColumn<SparePartsDTO,String> colStockStatus;
    public TableColumn<SparePartsDTO,Void> colActions;
    public TableView<SparePartsDTO> tblSpareParts;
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
        sparePartsDTO.setStockQuantity(Integer.valueOf(String.valueOf(Integer.valueOf(txtStockQuantity.getText().trim()))));
        sparePartsDTO.setCompatibleDevice(txtCompatibleDevice.getText().trim());
        sparePartsDTO.setMinimumStockLevel(Integer.valueOf(String.valueOf(Integer.valueOf(txtMinmiumStock.getText().trim()))));
        sparePartsDTO.setUnitPrice(Double.valueOf(String.valueOf(Double.valueOf(txtUnitPrice.getText()))));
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
        colPartId.setCellValueFactory(new PropertyValueFactory<>("partId"));
        colPartName.setCellValueFactory(new  PropertyValueFactory<>("partName"));
        colDevice.setCellValueFactory(new PropertyValueFactory<>("compatibleDevice"));
        colMinStock.setCellValueFactory(new PropertyValueFactory<>("minimumStockLevel"));
        colUnitPrice.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));
        colCategory.setCellValueFactory(new  PropertyValueFactory<>("category"));
        colQuantity.setCellValueFactory(new PropertyValueFactory<>("stockQuantity"));
        colStockStatus.setCellValueFactory(new PropertyValueFactory<>("stockStatus"));
        addActionButtons();
        getAllSparePartDetails();
        getCategory();
    }
    public void getCategory(){

        cmbCategory.getItems().clear();
        List<String> category=service.getAllCategory();
        cmbCategory.getItems().addAll(category);

    }
    public  void  getAllSparePartDetails(){
        List<SparePartsDTO> spareParts=service.getAllSparePartsDetails();
        tblSpareParts.getItems().addAll(spareParts);
    }
    private void addActionButtons() {
        colActions.setCellFactory(param ->new TableCell<>() {
                    private final Button btnUpdate = new Button("✎");
                    private final Button btnDelete = new Button("🗑");

                    {
                        btnUpdate.setStyle(
                                "-fx-background-color: #E8F1FF;" +
                                        "-fx-text-fill: #2563EB;" +
                                        "-fx-font-size: 16px;" +
                                        "-fx-font-weight: bold;" +
                                        "-fx-background-radius: 6;" +
                                        "-fx-cursor: hand;" +
                                        "-fx-min-width: 35px;"
                        );
                        btnDelete.setStyle(
                                "-fx-background-color: #FEECEC;" +
                                        "-fx-text-fill: #DC2626;" +
                                        "-fx-font-size: 16px;" +
                                        "-fx-font-weight: bold;" +
                                        "-fx-background-radius: 6;" +
                                        "-fx-cursor: hand;" +
                                        "-fx-min-width: 35px;"
                        );

                        btnUpdate.setOnAction(
                                actionEvent -> {
                                    SparePartsDTO spareParts = getTableView().getItems().get(getIndex());
                                    updateRepair(spareParts);
                                }
                        );
                        btnDelete.setOnAction(
                                actionEvent -> {
                                    dto.SparePartsDTO spareParts = getTableView().getItems().get(getIndex());
                                    deleteRepair(spareParts);
                                }
                        );

                    }

                    public void updateItem(Void item, boolean empty) {
                        super.updateItem(item, empty);

                        if (empty) {
                            setGraphic(null);
                        } else {
                            HBox buttons = new HBox(8, btnUpdate, btnDelete);
                            buttons.setAlignment(Pos.CENTER);
                            setGraphic(buttons);
                        }
                    }


                }
        );
    }

    private  void updateRepair(SparePartsDTO sparePartsDTO){

    }
    private  void deleteRepair(SparePartsDTO sparePartsDTO){

    }
}
