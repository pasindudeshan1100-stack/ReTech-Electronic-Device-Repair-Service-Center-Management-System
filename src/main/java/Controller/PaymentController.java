package Controller;

import Scene.SceneManager;
import Service.Impl.PaymentServiceImpl;
import Service.Impl.RepairPartsAllocationServiceImpl;
import Service.PaymentService;
import Service.RepairPartsAllocationService;
import dto.AllocatedPartsDTO;
import dto.RepairAllocationDTO;
import dto.RepairDTO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyEvent;

import java.net.URL;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.ResourceBundle;

public class PaymentController implements Initializable {

    RepairPartsAllocationService service=new RepairPartsAllocationServiceImpl();
    PaymentService paymentService=new PaymentServiceImpl();

    public ComboBox cmbRepairId;
    public TextField txtCustomer;
    public TextField txtDevice;
    public TextField txtInvoiceId;
    public Label lblInvoiceDate;
    public Label lblPartsTotal;
    public TableView<AllocatedPartsDTO> tblInvoiceParts;
    public TableColumn<AllocatedPartsDTO,String> colPartId;
    public TableColumn<AllocatedPartsDTO,String> colPartName;
    public TableColumn<AllocatedPartsDTO,Integer> colQuantity;
    public TableColumn<AllocatedPartsDTO,Double> colUnitPrice;
    public TableColumn<AllocatedPartsDTO,Double> colLineTotal;
    public TextField txtAmountPaid;
    public ComboBox cmbPaymentMethod;
    public TextField txtChange;
    public Label lblPaymentMessage;
    public Label lblSummaryParts;
    public TextField txtServiceCharge;
    public Label txtGrandTotal;

    private double partsTotal=0;
    private double fullPayement=0;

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
            new Alert(Alert.AlertType.INFORMATION,
                    "Please enter Repair ID!").show();
        }

        RepairDTO repairDTO=service.searchRepairDetails(repairId);

        if (repairDTO != null){
            txtCustomer.setText(repairDTO.getCustomerName());
            txtDevice.setText(repairDTO.getDeviceType());


        }else {
            new Alert(Alert.AlertType.ERROR,
                    "RepairId not found!").show();
        }

        List<AllocatedPartsDTO> list=paymentService.getAllocatedPartsDetails(repairId);
        ObservableList<AllocatedPartsDTO> observableList= FXCollections.observableArrayList(list);

        tblInvoiceParts.setItems(observableList);
        calculatePartsTotal();
    }
    public  void getRepairId(){
        cmbRepairId.getItems().clear();
        List<String> getRepair=service.getRepairId();
        cmbRepairId.getItems().addAll(getRepair);
    }

    public void calculateChange(ActionEvent actionEvent) {
    }

    public void calculateTotal(ActionEvent actionEvent) {

        String serviceChargeText=txtServiceCharge.getText().trim();
        if(serviceChargeText.isEmpty()){
            new Alert(Alert.AlertType.ERROR,"Please enter the Service Charge !");

            return;
        }
        double serviceCharge = Double.parseDouble(serviceChargeText);
        if (serviceCharge <0){
            new Alert(Alert.AlertType.ERROR,"Service Charge cannot be negative!");
            return;
        }
        fullPayement=partsTotal+serviceCharge;
        txtGrandTotal.setText(String.format("LKR %.2f",fullPayement));
        lblPaymentMessage.setText("Grand Total calculated successfully.");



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
        txtInvoiceId.setText("inv"+System.currentTimeMillis());
        lblInvoiceDate.setText(LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
        cmbPaymentMethod.getItems().addAll("cash","card");
        colPartId.setCellValueFactory(
                new PropertyValueFactory<>("partId")
        );

        colPartName.setCellValueFactory(
                new PropertyValueFactory<>("partName")
        );

        colQuantity.setCellValueFactory(
                new PropertyValueFactory<>("quantity")
        );

        colUnitPrice.setCellValueFactory(
                new PropertyValueFactory<>("unitPrice")
        );

        colLineTotal.setCellValueFactory(
                new PropertyValueFactory<>("total")
        );
        getRepairId();
    }
    private void calculatePartsTotal(){
        partsTotal=0;

        for (AllocatedPartsDTO dto: tblInvoiceParts.getItems()){
            partsTotal+=dto.getTotal();
        }
        lblPartsTotal.setText(String.format("LKR %.2f",partsTotal));
        lblSummaryParts.setText(String.format("LKR %.2f",partsTotal));


    }
}
