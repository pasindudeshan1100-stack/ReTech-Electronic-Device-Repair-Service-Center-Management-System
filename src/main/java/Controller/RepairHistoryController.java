
package Controller;

import Scene.SceneManager;
import Service.Impl.RepairHistoryServiceImpl;
import Service.RepairHistoryService;
import dto.AllocatedPartsDTO;
import dto.RepairHistoryDTO;
import entity.PaymentEntity;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.time.LocalDate;
import java.util.List;
import java.util.ResourceBundle;

public class RepairHistoryController implements Initializable {

    private final RepairHistoryService service =
            new RepairHistoryServiceImpl();

    private final ObservableList<RepairHistoryDTO> repairHistoryList =
            FXCollections.observableArrayList();

    public TextField txtSearch;
    public DatePicker dpFromDate;
    public DatePicker dpToDate;
    public ComboBox<String> cmbStatus;
    public Label lblRecordCount;

    public TableView<RepairHistoryDTO> tblRepairHistory;
    public TableColumn<RepairHistoryDTO, String> colRepairId;
    public TableColumn<RepairHistoryDTO, String> colDevice;
    public TableColumn<RepairHistoryDTO, String> colCustomer;
    public TableColumn<RepairHistoryDTO, LocalDate> colReceivedDate;
    public TableColumn<RepairHistoryDTO, LocalDate> colCompletedDate;
    public TableColumn<RepairHistoryDTO, String> colFinalStatus;
    public TableColumn<RepairHistoryDTO, Double> colInvoiceTotal;

    public TextField txtRepairId;
    public TextField txtCustomer;
    public TextField txtDevice;
    public TextField txtTechnician;
    public TextField txtReportedFault;
    public TextField txtDiagnosis;
    public TextField txtFinalStatus;
    public TextField txtInvoiceTotal;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        // Table Column Mapping
        colRepairId.setCellValueFactory(
                new PropertyValueFactory<>("repairId"));

        colDevice.setCellValueFactory(
                new PropertyValueFactory<>("device"));

        colCustomer.setCellValueFactory(
                new PropertyValueFactory<>("customer"));

        colReceivedDate.setCellValueFactory(
                new PropertyValueFactory<>("receivedDate"));

        colCompletedDate.setCellValueFactory(
                new PropertyValueFactory<>("completedDate"));

        colFinalStatus.setCellValueFactory(
                new PropertyValueFactory<>("finalStatus"));

        // FIX: Invoice Total property name
        colInvoiceTotal.setCellValueFactory(
                new PropertyValueFactory<>("invoiceTotal"));

        // Display Invoice Total with 2 decimal places
        colInvoiceTotal.setCellFactory(column ->
                new TableCell<RepairHistoryDTO, Double>() {

                    @Override
                    protected void updateItem(Double item, boolean empty) {
                        super.updateItem(item, empty);

                        if (empty || item == null) {
                            setText(null);
                        } else {
                            setText(String.format("LKR %.2f", item));
                        }
                    }
                });

        // Status ComboBox
        cmbStatus.setItems(FXCollections.observableArrayList(
                "All Statuses",
                "Received",
                "Diagnosing",
                "In Progress",
                "Ready for Collection",
                "Collected",
                "Cancelled"
        ));

        cmbStatus.setValue("All Statuses");

        // Table Data
        tblRepairHistory.setItems(repairHistoryList);

        // Selected Row Listener
        tblRepairHistory.getSelectionModel()
                .selectedItemProperty()
                .addListener((observable, oldValue, newValue) -> {

                    if (newValue != null) {
                        loadRepairDetails(newValue);
                    } else {
                        clearDetails();
                    }
                });

        loadRepairHistory();
    }

    // SEARCH RECORDS
    public void searchRecords(ActionEvent actionEvent) {

        LocalDate fromDate = dpFromDate.getValue();
        LocalDate toDate = dpToDate.getValue();

        if (fromDate != null && toDate != null
                && fromDate.isAfter(toDate)) {

            showAlert(Alert.AlertType.WARNING,
                    "Invalid Date",
                    "From Date cannot be after To Date.");

            return;
        }

        String search = txtSearch.getText();

        if (search == null) {
            search = "";
        }

        search = search.trim();

        String status = cmbStatus.getValue();

        if (status == null) {
            status = "All Statuses";
        }

        loadRecords(search, fromDate, toDate, status);
    }

    // RESET FILTERS
    public void resetFilters(ActionEvent actionEvent) {

        txtSearch.clear();

        dpFromDate.setValue(null);
        dpToDate.setValue(null);

        cmbStatus.setValue("All Statuses");

        loadRepairHistory();
    }

    // LOAD ALL RECORDS
    private void loadRepairHistory() {

        loadRecords("", null, null, "All Statuses");
    }

    // LOAD SEARCH RESULTS
    private void loadRecords(
            String search,
            LocalDate fromDate,
            LocalDate toDate,
            String status) {

        try {

            List<RepairHistoryDTO> records =
                    service.searchRecords(
                            search,
                            fromDate,
                            toDate,
                            status
                    );

            repairHistoryList.setAll(records);

            tblRepairHistory.refresh();

            lblRecordCount.setText(
                    repairHistoryList.size() + " Records"
            );

            clearDetails();

        } catch (Exception e) {

            e.printStackTrace();

            showAlert(Alert.AlertType.ERROR,
                    "Database Error",
                    "Unable to load repair history records.\n"
                            + e.getMessage());
        }
    }

    // LOAD SELECTED REPAIR DETAILS
    private void loadRepairDetails(RepairHistoryDTO dto) {

        txtRepairId.setText(dto.getRepairId());

        txtCustomer.setText(dto.getCustomer());

        txtDevice.setText(dto.getDevice());

        txtTechnician.setText(dto.getTechnician());

        txtReportedFault.setText(dto.getReportedFault());

        txtDiagnosis.setText(dto.getDiagnosis());

        txtFinalStatus.setText(dto.getFinalStatus());

        txtInvoiceTotal.setText(
                String.format("%.2f",
                        dto.getInvoiceTotal() == null
                                ? 0.0
                                : dto.getInvoiceTotal())
        );
    }

    // CLEAR DETAILS
    private void clearDetails() {

        txtRepairId.clear();
        txtCustomer.clear();
        txtDevice.clear();
        txtTechnician.clear();
        txtReportedFault.clear();
        txtDiagnosis.clear();
        txtFinalStatus.clear();
        txtInvoiceTotal.clear();
    }

    // VIEW ALLOCATED PARTS
    public void viewAllocatedParts(ActionEvent actionEvent) {

        RepairHistoryDTO selected =
                tblRepairHistory.getSelectionModel().getSelectedItem();

        if (selected == null) {

            showAlert(Alert.AlertType.WARNING,
                    "No Selection",
                    "Please select a repair record first.");

            return;
        }

        try {

            List<AllocatedPartsDTO> parts =
                    service.getAllocatedParts(selected.getRepairId());

            if (parts == null || parts.isEmpty()) {

                showAlert(Alert.AlertType.INFORMATION,
                        "Allocated Parts",
                        "No allocated parts found for this repair.");

                return;
            }

            StringBuilder details = new StringBuilder();

            details.append("Allocated Parts\n\n");

            for (AllocatedPartsDTO part : parts) {

                details.append("Part ID: ")
                        .append(part.getPartId())
                        .append("\n");

                details.append("Part Name: ")
                        .append(part.getPartName())
                        .append("\n");

                details.append("Quantity: ")
                        .append(part.getQuantity())
                        .append("\n");

                details.append("Unit Price: LKR ")
                        .append(part.getUnitPrice())
                        .append("\n");

                details.append("Total: LKR ")
                        .append(part.getTotal())
                        .append("\n");

                details.append("-------------------------\n");
            }

            Alert alert = new Alert(Alert.AlertType.INFORMATION);

            alert.setTitle("Allocated Parts");

            alert.setHeaderText(
                    "Repair ID: " + selected.getRepairId());

            alert.setContentText(details.toString());

            alert.getDialogPane().setMinWidth(450);

            alert.showAndWait();

        } catch (Exception e) {

            e.printStackTrace();

            showAlert(Alert.AlertType.ERROR,
                    "Error",
                    "Unable to load allocated parts.\n" + e.getMessage());
        }
    }

    // VIEW SAVED INVOICE
    public void viewSavedInvoice(ActionEvent actionEvent) {

        RepairHistoryDTO selected =
                tblRepairHistory.getSelectionModel().getSelectedItem();

        if (selected == null) {

            showAlert(Alert.AlertType.WARNING,
                    "No Selection",
                    "Please select a repair record first.");

            return;
        }

        try {

            PaymentEntity invoice =
                    service.getInvoice(selected.getRepairId());

            if (invoice == null) {

                showAlert(Alert.AlertType.INFORMATION,
                        "Invoice Not Found",
                        "No saved invoice found for this repair.");

                return;
            }

            String details =
                    "Invoice ID: " + invoice.getInvoiceId() +
                            "\nRepair ID: " + invoice.getRepairId() +
                            "\nInvoice Date: " + invoice.getInvoiceDate() +
                            "\nFull Payment: LKR " + invoice.getFullPayment() +
                            "\nAmount Paid: LKR " + invoice.getAmountPaid() +
                            "\nChange: LKR " + invoice.getChangeAmount() +
                            "\nPayment Method: " + invoice.getPaymentMethod();

            showAlert(Alert.AlertType.INFORMATION,
                    "Saved Invoice",
                    details);

        } catch (Exception e) {

            e.printStackTrace();

            showAlert(Alert.AlertType.ERROR,
                    "Invoice Error",
                    "Unable to load saved invoice.\n" + e.getMessage());
        }
    }

    // NAVIGATION METHODS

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

    // ALERT
    private void showAlert(
            Alert.AlertType type,
            String title,
            String message) {

        Alert alert = new Alert(type);

        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }
}
