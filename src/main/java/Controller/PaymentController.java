package Controller;

import Scene.SceneManager;
import Service.Impl.PaymentServiceImpl;
import Service.Impl.RepairPartsAllocationServiceImpl;
import Service.PaymentService;
import Service.RepairPartsAllocationService;
import dto.AllocatedPartsDTO;
import dto.PaymentDTO;
import dto.RepairAllocationDTO;
import dto.RepairDTO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.print.PrinterJob;
import javafx.stage.Stage;


import java.io.IOException;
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

        Double serviceCharge=paymentService.getServiceCharge(repairId);
        if (serviceCharge != null){
            txtServiceCharge.setText(String.valueOf(serviceCharge));
        }
        calculatePartsTotal();
    }
    public  void getRepairId(){
        cmbRepairId.getItems().clear();
        List<String> getRepair=service.getRepairId();
        cmbRepairId.getItems().addAll(getRepair);
    }

    public void calculateChange(ActionEvent actionEvent) {
        try {
            if (fullPayement<=0){
                new Alert(Alert.AlertType.ERROR,"Please calculate Grand Total first!");
            }
            String amountText=txtAmountPaid.getText().trim();
            if (amountText.isEmpty()){
                new Alert(Alert.AlertType.ERROR,"Please enter Amount Paid!");
                return;
            }
            double amountPaid= Double.parseDouble(amountText);

            if (amountPaid <0){
                new Alert(Alert.AlertType.ERROR,"Amount Paid cannot be negative");
                return;
            }
            if (amountPaid < fullPayement){
                txtChange.setText("0.00");
                lblPaymentMessage.setText(
                        String.format("Balance Due: LKR %.2f",fullPayement-amountPaid));
                return;
            }
            Double change=amountPaid-fullPayement;
            txtChange.setText(String.format("%.2f",change));
            lblPaymentMessage.setText(
                    "Your Payment Successfully\n" +
                            "Invoice ID: " + txtInvoiceId.getText() +
                            "\nGrand Total: LKR " + String.format("%.2f", fullPayement)+
                            "\nAmountPaid:  LKR" + String.format("%.2f",amountPaid)+
                            "\nPayment Method: " + cmbPaymentMethod.getValue()+
                            "\nChange: LKR" +String.format("%.2f",change)
            );
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR,"Please enter a valid Amount Paid!");
        }
    }

    public void calculateTotal(ActionEvent actionEvent) {
    try {
        String serviceChargeText = txtServiceCharge.getText().trim();
        double serviceCharge = Double.parseDouble(serviceChargeText);
        if (serviceCharge < 0) {
            new Alert(Alert.AlertType.ERROR, "Service Charge cannot be negative!");
            return;
        }
        fullPayement = partsTotal + serviceCharge;
        txtGrandTotal.setText(String.format("LKR %.2f", fullPayement));
        lblPaymentMessage.setText("Grand Total calculated successfully.");
    } catch (Exception e) {
        new Alert(Alert.AlertType.ERROR,"Invalid Input. Please enter a valid Service Charge!");
    }


    }

    public void clearFields(ActionEvent actionEvent) {
        cmbRepairId.getSelectionModel().clearSelection();

        txtCustomer.clear();
        txtDevice.clear();

        txtAmountPaid.clear();
        txtServiceCharge.clear();

        txtChange.setText("0.00");

        cmbPaymentMethod.getSelectionModel().clearSelection();

        tblInvoiceParts.getItems().clear();

        partsTotal = 0;
        fullPayement = 0;

        lblPartsTotal.setText("LKR 0.00");
        lblSummaryParts.setText("LKR 0.00");
        txtGrandTotal.setText("LKR 0.00");

        lblPaymentMessage.setText("");

        txtInvoiceId.setText(
                "INV-" + System.currentTimeMillis()
        );

        lblInvoiceDate.setText(
                LocalDate.now().format(
                        DateTimeFormatter.ofPattern("yyyy-MM-dd")
                )
        );
    }

    public void saveInvoice(ActionEvent actionEvent) {

        try {
            if (cmbRepairId.getValue() == null) {
                new Alert(Alert.AlertType.ERROR,
                        "Please select Repair ID!").show();
                return;
            }

            if (fullPayement <= 0) {
                new Alert(Alert.AlertType.ERROR,
                        "Please calculate Grand Total first!").show();
                return;
            }

            if (txtAmountPaid.getText().trim().isEmpty()) {
                new Alert(Alert.AlertType.ERROR,
                        "Please enter Amount Paid!").show();
                return;
            }

            if (cmbPaymentMethod.getValue() == null) {
                new Alert(Alert.AlertType.ERROR,
                        "Please select Payment Method!").show();
                return;
            }

            double amountPaid = Double.parseDouble(txtAmountPaid.getText());
            double change = Double.parseDouble(txtChange.getText());

            if (amountPaid < fullPayement) {
                new Alert(Alert.AlertType.ERROR,
                        "Full payment is required!").show();
                return;
            }

            PaymentDTO paymentDTO = new PaymentDTO();

            paymentDTO.setInvoiceId(txtInvoiceId.getText().trim());
            paymentDTO.setInvoiceDate(LocalDate.parse(lblInvoiceDate.getText()));
            paymentDTO.setFullPayment(fullPayement);
            paymentDTO.setAmountPaid(amountPaid);
            paymentDTO.setChange(change);
            paymentDTO.setPaymentMethod(cmbPaymentMethod.getValue().toString());

            Boolean isAdded = paymentService.saveInvoice(paymentDTO);

            if (isAdded) {
                new Alert(Alert.AlertType.INFORMATION,
                        "Invoice Details Saved Successfully!").show();

                generateInvoiceId();

            } else {
                new Alert(Alert.AlertType.ERROR,
                        "Failed to save Invoice Details!").show();
            }

        } catch (Exception e) {
            e.printStackTrace();

            new Alert(Alert.AlertType.ERROR,
                    "Error saving Invoice: " + e.getMessage()).show();
        }
    }

    public void printInvoice(ActionEvent actionEvent) {
        FXMLLoader loader=new FXMLLoader(getClass().getResource("/view/PrintInvoice.fxml"));
        try {
            Parent root=loader.load();
            InvoiceReciptController reciptController=loader.getController();
            reciptController.invoiceData(
                    txtInvoiceId.getText(),
                    cmbRepairId.getValue(),
                    lblInvoiceDate.getText(),
                    txtCustomer.getText(),
                    txtDevice.getText(),
                    tblInvoiceParts.getItems(),
                    partsTotal,
                    txtServiceCharge.getText().trim(),
                    fullPayement,
                    txtAmountPaid.getText().trim(),
                    cmbPaymentMethod.getValue(),
                    txtChange.getText().trim()
            );
            Stage stage=new Stage();
            stage.setTitle("ReTECH - Payment Receipt");
            stage.setScene(new Scene(root));
            stage.setResizable(false);
            stage.initOwner(tblInvoiceParts.getScene().getWindow());
            stage.show();
            root.layout();;
            root.applyCss();
            PrinterJob printerJob=PrinterJob.createPrinterJob();
            if(printerJob == null){
                new Alert(Alert.AlertType.ERROR, "No printer available!");

            }
            if (printerJob.showPrintDialog(stage)){
                boolean succsess=printerJob.printPage(root);
                if (succsess){
                    printerJob.endJob();
                    new Alert(Alert.AlertType.INFORMATION,"Invoice printed successfully!");
                    stage.close();
                }else {
                    printerJob.cancelJob();
                    new Alert(Alert.AlertType.ERROR,"Invoice printing failed!");
                }

            }

        } catch (IOException e) {
            new Alert(Alert.AlertType.ERROR,"Unable to load Invoice FXML!");
        }



    }

    public void exportPDF(ActionEvent actionEvent) {
        new Alert(
                Alert.AlertType.INFORMATION,
                "PDF export requires a PDF library and invoice document generation."
        ).show();
    }

    private void generateInvoiceId() {
        String invoiceId = "INV-" +
                java.util.UUID.randomUUID().toString()
                        .substring(0, 8).toUpperCase();

        txtInvoiceId.setText(invoiceId);
    }
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        generateInvoiceId();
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
