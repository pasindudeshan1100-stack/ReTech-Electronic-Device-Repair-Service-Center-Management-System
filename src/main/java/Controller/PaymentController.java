
package Controller;

import Scene.SceneManager;
import Service.Impl.PaymentServiceImpl;
import Service.Impl.RepairPartsAllocationServiceImpl;
import Service.PaymentService;
import Service.RepairPartsAllocationService;
import dto.AllocatedPartsDTO;
import dto.PaymentDTO;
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


import javafx.stage.FileChooser;
import java.io.File;
import java.io.FileOutputStream;

import org.openpdf.text.Document;
import org.openpdf.text.PageSize;
import org.openpdf.text.Paragraph;
import org.openpdf.text.Font;
import org.openpdf.text.Phrase;
import org.openpdf.text.Element;
import org.openpdf.text.pdf.PdfWriter;
import org.openpdf.text.pdf.PdfPTable;
import org.openpdf.text.pdf.PdfPCell;


public class PaymentController implements Initializable {

    RepairPartsAllocationService service = new RepairPartsAllocationServiceImpl();
    PaymentService paymentService = new PaymentServiceImpl();

    public ComboBox cmbRepairId;
    public TextField txtCustomer;
    public TextField txtDevice;
    public TextField txtInvoiceId;
    public Label lblInvoiceDate;
    public Label lblPartsTotal;

    public TableView<AllocatedPartsDTO> tblInvoiceParts;
    public TableColumn<AllocatedPartsDTO, String> colPartId;
    public TableColumn<AllocatedPartsDTO, String> colPartName;
    public TableColumn<AllocatedPartsDTO, Integer> colQuantity;
    public TableColumn<AllocatedPartsDTO, Double> colUnitPrice;
    public TableColumn<AllocatedPartsDTO, Double> colLineTotal;

    public TextField txtAmountPaid;
    public ComboBox cmbPaymentMethod;
    public TextField txtChange;
    public Label lblPaymentMessage;
    public Label lblSummaryParts;
    public TextField txtServiceCharge;
    public Label txtGrandTotal;

    private double partsTotal = 0;
    private double fullPayement = 0;

    public void dashboardOnAction(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/MainDashboard.fxml");
    }

    public void customerOnAction(ActionEvent actionEvent) {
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

        if (cmbRepairId.getValue() == null) {
            new Alert(Alert.AlertType.ERROR,
                    "Please select Repair ID!").showAndWait();
            return;
        }

        String repairId = cmbRepairId.getValue().toString().trim();

        if (repairId.isEmpty()) {
            new Alert(Alert.AlertType.ERROR,
                    "Please enter Repair ID!").showAndWait();
            return;
        }

        RepairDTO repairDTO = service.searchRepairDetails(repairId);

        if (repairDTO == null) {
            new Alert(Alert.AlertType.ERROR,
                    "Repair ID not found!").showAndWait();
            return;
        }

        txtCustomer.setText(repairDTO.getCustomerName());
        txtDevice.setText(repairDTO.getDeviceType());

        List<AllocatedPartsDTO> list =
                paymentService.getAllocatedPartsDetails(repairId);

        ObservableList<AllocatedPartsDTO> observableList =
                FXCollections.observableArrayList(list);

        tblInvoiceParts.setItems(observableList);

        Double serviceCharge = paymentService.getServiceCharge(repairId);

        if (serviceCharge != null) {
            txtServiceCharge.setText(String.valueOf(serviceCharge));
        } else {
            txtServiceCharge.clear();
        }

        calculatePartsTotal();

        fullPayement = 0;
        txtGrandTotal.setText("LKR 0.00");
        txtAmountPaid.clear();
        txtChange.setText("0.00");
        lblPaymentMessage.setText("");
    }


    public void getRepairId() {

        cmbRepairId.getItems().clear();

        List<String> getRepair = service.getRepairId();

        cmbRepairId.getItems().addAll(getRepair);
    }


    public void calculateChange(ActionEvent actionEvent) {

        try {

            if (fullPayement <= 0) {
                new Alert(Alert.AlertType.ERROR,
                        "Please calculate Grand Total first!").showAndWait();
                return;
            }

            String amountText = txtAmountPaid.getText().trim();

            if (amountText.isEmpty()) {
                new Alert(Alert.AlertType.ERROR,
                        "Please enter Amount Paid!").showAndWait();
                return;
            }

            if (cmbPaymentMethod.getValue() == null) {
                new Alert(Alert.AlertType.ERROR,
                        "Please select Payment Method!").showAndWait();
                return;
            }

            double amountPaid = Double.parseDouble(amountText);

            if (amountPaid < 0) {
                new Alert(Alert.AlertType.ERROR,
                        "Amount Paid cannot be negative!").showAndWait();
                return;
            }

            if (amountPaid < fullPayement) {

                txtChange.setText("0.00");

                lblPaymentMessage.setText(
                        String.format(
                                "Balance Due: LKR %.2f",
                                fullPayement - amountPaid
                        )
                );

                return;
            }

            double change = amountPaid - fullPayement;

            txtChange.setText(String.format("%.2f", change));

            lblPaymentMessage.setText(
                    "Payment Details\n" +
                            "Invoice ID: " + txtInvoiceId.getText() +
                            "\nGrand Total: LKR " +
                            String.format("%.2f", fullPayement) +
                            "\nAmount Paid: LKR " +
                            String.format("%.2f", amountPaid) +
                            "\nPayment Method: " + cmbPaymentMethod.getValue() +
                            "\nChange: LKR " +
                            String.format("%.2f", change)
            );

        } catch (NumberFormatException e) {

            new Alert(Alert.AlertType.ERROR,
                    "Please enter a valid Amount Paid!").showAndWait();

        } catch (Exception e) {

            new Alert(Alert.AlertType.ERROR,
                    "Unable to calculate change: " + e.getMessage()).showAndWait();
        }
    }


    public void calculateTotal(ActionEvent actionEvent) {

        try {

            String serviceChargeText =
                    txtServiceCharge.getText().trim();

            if (serviceChargeText.isEmpty()) {
                new Alert(Alert.AlertType.ERROR,
                        "Please enter Service Charge!").showAndWait();
                return;
            }

            double serviceCharge =
                    Double.parseDouble(serviceChargeText);

            if (serviceCharge < 0) {
                new Alert(Alert.AlertType.ERROR,
                        "Service Charge cannot be negative!").showAndWait();
                return;
            }

            fullPayement = partsTotal + serviceCharge;

            txtGrandTotal.setText(
                    String.format("LKR %.2f", fullPayement)
            );

            txtAmountPaid.clear();
            txtChange.setText("0.00");

            lblPaymentMessage.setText(
                    "Grand Total calculated successfully."
            );

        } catch (NumberFormatException e) {

            new Alert(Alert.AlertType.ERROR,
                    "Invalid Input. Please enter a valid Service Charge!").showAndWait();

        } catch (Exception e) {

            new Alert(Alert.AlertType.ERROR,
                    "Unable to calculate Grand Total: " + e.getMessage()).showAndWait();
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

        generateInvoiceId();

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
                        "Please select Repair ID!").showAndWait();
                return;
            }

            if (fullPayement <= 0) {
                new Alert(Alert.AlertType.ERROR,
                        "Please calculate Grand Total first!").showAndWait();
                return;
            }

            if (txtAmountPaid.getText().trim().isEmpty()) {
                new Alert(Alert.AlertType.ERROR,
                        "Please enter Amount Paid!").showAndWait();
                return;
            }

            if (cmbPaymentMethod.getValue() == null) {
                new Alert(Alert.AlertType.ERROR,
                        "Please select Payment Method!").showAndWait();
                return;
            }

            double amountPaid =
                    Double.parseDouble(txtAmountPaid.getText().trim());

            if (amountPaid < 0) {
                new Alert(Alert.AlertType.ERROR,
                        "Amount Paid cannot be negative!").showAndWait();
                return;
            }

            if (amountPaid < fullPayement) {
                new Alert(Alert.AlertType.ERROR,
                        "Full payment is required!").showAndWait();
                return;
            }


            double change = amountPaid - fullPayement;

            txtChange.setText(String.format("%.2f", change));

            PaymentDTO paymentDTO = new PaymentDTO();

            paymentDTO.setInvoiceId(txtInvoiceId.getText().trim());

            paymentDTO.setInvoiceDate(
                    LocalDate.parse(lblInvoiceDate.getText())
            );

            paymentDTO.setFullPayment(fullPayement);
            paymentDTO.setAmountPaid(amountPaid);
            paymentDTO.setChange(change);
            paymentDTO.setRepairId(String.valueOf(cmbRepairId.getValue()));

            paymentDTO.setPaymentMethod(
                    cmbPaymentMethod.getValue().toString()
            );

            Boolean isAdded = paymentService.saveInvoice(paymentDTO);

            if (Boolean.TRUE.equals(isAdded)) {

                new Alert(Alert.AlertType.INFORMATION,
                        "Invoice Details Saved Successfully!").showAndWait();

                generateInvoiceId();

            } else {

                new Alert(Alert.AlertType.ERROR,
                        "Failed to save Invoice Details!").showAndWait();
            }

        } catch (NumberFormatException e) {

            new Alert(Alert.AlertType.ERROR,
                    "Please enter valid Amount Paid!").showAndWait();

        } catch (Exception e) {

            e.printStackTrace();

            new Alert(Alert.AlertType.ERROR,
                    "Error saving Invoice: " + e.getMessage()).showAndWait();
        }
    }

    public void printInvoice(ActionEvent actionEvent) {

        try {

            if (cmbRepairId.getValue() == null) {
                new Alert(
                        Alert.AlertType.ERROR,
                        "Please select Repair ID!"
                ).showAndWait();
                return;
            }

            if (fullPayement <= 0) {
                new Alert(
                        Alert.AlertType.ERROR,
                        "Please calculate Grand Total first!"
                ).showAndWait();
                return;
            }

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/view/PrintInvoice.fxml")
            );

            Parent root = loader.load();

            InvoiceReciptController receiptController =
                    loader.getController();

            receiptController.invoiceData(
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

            Stage stage = new Stage();

            stage.setTitle("ReTECH - Payment Receipt");
            stage.setScene(new Scene(root));
            stage.setResizable(false);

            stage.initOwner(
                    tblInvoiceParts.getScene().getWindow()
            );

            stage.sizeToScene();
            stage.show();

            // Apply FXML CSS and layout before printing
            root.applyCss();
            root.layout();

            PrinterJob printerJob = PrinterJob.createPrinterJob();

            if (printerJob == null) {

                new Alert(
                        Alert.AlertType.ERROR,
                        "No printer available!"
                ).showAndWait();

                stage.close();
                return;
            }

            if (printerJob.showPrintDialog(stage)) {

                // Print the complete FXML root layout
                boolean success = printerJob.printPage(root);

                if (success) {

                    printerJob.endJob();

                    new Alert(
                            Alert.AlertType.INFORMATION,
                            "Invoice printed successfully!"
                    ).showAndWait();

                } else {

                    printerJob.cancelJob();

                    new Alert(
                            Alert.AlertType.ERROR,
                            "Invoice printing failed!"
                    ).showAndWait();
                }

            } else {

                printerJob.cancelJob();
            }

            stage.close();

        } catch (Exception e) {

            e.printStackTrace();

            new Alert(
                    Alert.AlertType.ERROR,
                    "Unable to print Invoice: " + e.getMessage()
            ).showAndWait();
        }
    }



    public void exportPDF(ActionEvent actionEvent) {

        if (cmbRepairId.getValue() == null) {
            new Alert(Alert.AlertType.ERROR,
                    "Please select Repair ID!").showAndWait();
            return;
        }

        if (fullPayement <= 0) {
            new Alert(Alert.AlertType.ERROR,
                    "Please calculate Grand Total first!").showAndWait();
            return;
        }

        FileChooser fileChooser = new FileChooser();

        fileChooser.setTitle("Save Invoice PDF");

        fileChooser.setInitialFileName(
                txtInvoiceId.getText() + "_Invoice.pdf"
        );

        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter(
                        "PDF Files", "*.pdf"
                )
        );

        File file = fileChooser.showSaveDialog(
                tblInvoiceParts.getScene().getWindow()
        );

        if (file == null) {
            return;
        }

        Document document = new Document(PageSize.A4);

        try {

            PdfWriter.getInstance(
                    document,
                    new FileOutputStream(file)
            );

            document.open();

            Font titleFont = new Font(
                    Font.HELVETICA, 20, Font.BOLD
            );

            Font headingFont = new Font(
                    Font.HELVETICA, 13, Font.BOLD
            );

            Font normalFont = new Font(
                    Font.HELVETICA, 11, Font.NORMAL
            );


            Paragraph title = new Paragraph(
                    "ReTECH - REPAIR CENTER",
                    titleFont
            );

            title.setAlignment(Element.ALIGN_CENTER);
            document.add(title);

            Paragraph subtitle = new Paragraph(
                    "Electronic Device Repair Invoice\n\n",
                    normalFont
            );

            subtitle.setAlignment(Element.ALIGN_CENTER);
            document.add(subtitle);


            document.add(new Paragraph(
                    "Invoice ID: " + txtInvoiceId.getText(),
                    normalFont
            ));

            document.add(new Paragraph(
                    "Invoice Date: " + lblInvoiceDate.getText(),
                    normalFont
            ));

            document.add(new Paragraph(
                    "Repair ID: " + cmbRepairId.getValue(),
                    normalFont
            ));

            document.add(new Paragraph(
                    "Customer Name: " + txtCustomer.getText(),
                    normalFont
            ));

            document.add(new Paragraph(
                    "Device: " + txtDevice.getText() + "\n\n",
                    normalFont
            ));


            document.add(new Paragraph(
                    "Allocated Spare Parts",
                    headingFont
            ));

            PdfPTable table = new PdfPTable(5);

            table.setWidthPercentage(100);

            table.setSpacingBefore(10);

            table.setWidths(
                    new float[]{2, 3, 1.5f, 2, 2}
            );

            String[] headers = {
                    "Part ID",
                    "Part Name",
                    "Quantity",
                    "Unit Price",
                    "Total"
            };

            for (String header : headers) {

                PdfPCell cell = new PdfPCell(
                        new Phrase(header, headingFont)
                );

                cell.setHorizontalAlignment(
                        Element.ALIGN_CENTER
                );

                table.addCell(cell);
            }

            for (AllocatedPartsDTO dto :
                    tblInvoiceParts.getItems()) {

                table.addCell(
                        String.valueOf(dto.getPartId())
                );

                table.addCell(
                        String.valueOf(dto.getPartName())
                );

                table.addCell(
                        String.valueOf(dto.getQuantity())
                );

                table.addCell(
                        String.format("%.2f", dto.getUnitPrice())
                );

                table.addCell(
                        String.format("%.2f", dto.getTotal())
                );
            }

            document.add(table);


            document.add(new Paragraph("\n"));

            document.add(new Paragraph(
                    "Payment Summary",
                    headingFont
            ));

            document.add(new Paragraph(
                    "Parts Total: LKR " +
                            String.format("%.2f", partsTotal),
                    normalFont
            ));

            document.add(new Paragraph(
                    "Service Charge: LKR " +
                            txtServiceCharge.getText(),
                    normalFont
            ));

            document.add(new Paragraph(
                    "Grand Total: LKR " +
                            String.format("%.2f", fullPayement),
                    normalFont
            ));

            document.add(new Paragraph(
                    "Amount Paid: LKR " +
                            txtAmountPaid.getText(),
                    normalFont
            ));

            document.add(new Paragraph(
                    "Payment Method: " +
                            cmbPaymentMethod.getValue(),
                    normalFont
            ));

            document.add(new Paragraph(
                    "Change: LKR " +
                            txtChange.getText(),
                    normalFont
            ));

            document.add(new Paragraph("\n"));

            Paragraph footer = new Paragraph(
                    "Thank you for choosing ReTECH!",
                    headingFont
            );

            footer.setAlignment(Element.ALIGN_CENTER);

            document.add(footer);

            document.close();

            new Alert(
                    Alert.AlertType.INFORMATION,
                    "Invoice PDF exported successfully!\n" +
                            file.getAbsolutePath()
            ).showAndWait();

        } catch (Exception e) {

            if (document.isOpen()) {
                document.close();
            }

            e.printStackTrace();

            new Alert(
                    Alert.AlertType.ERROR,
                    "PDF Export Failed: " + e.getMessage()
            ).showAndWait();
        }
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

        lblInvoiceDate.setText(
                LocalDate.now().format(
                        DateTimeFormatter.ofPattern("yyyy-MM-dd")
                )
        );

        cmbPaymentMethod.getItems().addAll("cash", "card");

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


    private void calculatePartsTotal() {

        partsTotal = 0;

        for (AllocatedPartsDTO dto : tblInvoiceParts.getItems()) {

            partsTotal += dto.getTotal();
        }

        lblPartsTotal.setText(
                String.format("LKR %.2f", partsTotal)
        );

        lblSummaryParts.setText(
                String.format("LKR %.2f", partsTotal)
        );
    }
}
