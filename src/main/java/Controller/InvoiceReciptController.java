package Controller;

import dto.AllocatedPartsDTO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;

public class InvoiceReciptController {

    @FXML
    private VBox rootInvoice;

    @FXML
    private Label lblInvoiceId;
    @FXML
    private Label lblRepairId;
    @FXML
    private Label lblDate;
    @FXML
    private Label lblCustomer;
    @FXML
    private Label lblDevice;

    @FXML
    private TableView<AllocatedPartsDTO> tblInvoiceParts;
    @FXML
    private TableColumn<AllocatedPartsDTO, String> colPartId;
    @FXML
    private TableColumn<AllocatedPartsDTO, String> colPartName;
    @FXML
    private TableColumn<AllocatedPartsDTO, Integer> colQuantity;
    @FXML
    private TableColumn<AllocatedPartsDTO, Double> colUnitPrice;
    @FXML
    private TableColumn<AllocatedPartsDTO, Double> colLineTotal;

    @FXML
    private Label lblPartsTotal;
    @FXML
    private Label lblServiceCharge;
    @FXML
    private Label lblGrandTotal;
    @FXML
    private Label lblAmountPaid;
    @FXML
    private Label lblPaymentMethod;
    @FXML
    private Label lblChange;


    @FXML
    public void initialize() {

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
    }


    public void invoiceData(
            String invoiceId,
            Object repairId,
            String invoiceDate,
            String customer,
            String device,
            ObservableList<AllocatedPartsDTO> items,
            double partsTotal,
            String serviceCharge,
            double grandTotal,
            String amountPaid,
            Object paymentMethod,
            String change
    ) {

        // Invoice details
        lblInvoiceId.setText(invoiceId);
        lblRepairId.setText(String.valueOf(repairId));
        lblDate.setText(invoiceDate);
        lblCustomer.setText(customer);
        lblDevice.setText(device);

        // Spare part details
        if (items != null) {
            tblInvoiceParts.setItems(
                    FXCollections.observableArrayList(items)
            );
        } else {
            tblInvoiceParts.setItems(
                    FXCollections.observableArrayList()
            );
        }

        // Payment summary
        lblPartsTotal.setText(
                String.format("LKR %.2f", partsTotal)
        );

        lblServiceCharge.setText(
                String.format("LKR %.2f", parseAmount(serviceCharge))
        );

        lblGrandTotal.setText(
                String.format("LKR %.2f", grandTotal)
        );

        lblAmountPaid.setText(
                String.format("LKR %.2f", parseAmount(amountPaid))
        );

        lblPaymentMethod.setText(
                String.valueOf(paymentMethod)
        );

        lblChange.setText(
                String.format("LKR %.2f", parseAmount(change))
        );
    }


    private double parseAmount(String value) {

        try {
            if (value == null || value.trim().isEmpty()) {
                return 0.0;
            }

            return Double.parseDouble(value.trim());

        } catch (NumberFormatException e) {
            return 0.0;
        }
    }
}