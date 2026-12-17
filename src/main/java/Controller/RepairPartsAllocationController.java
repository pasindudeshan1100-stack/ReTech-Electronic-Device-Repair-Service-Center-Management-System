
package Controller;

import Scene.SceneManager;
import Service.Impl.RepairPartsAllocationServiceImpl;
import Service.RepairPartsAllocationService;
import dto.AllocatedPartsDTO;
import dto.RepairAllocationDTO;
import dto.RepairDTO;
import dto.SparePartsDTO;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.time.LocalDate;
import java.util.List;
import java.util.ResourceBundle;

public class RepairPartsAllocationController implements Initializable {

    RepairPartsAllocationService service = new RepairPartsAllocationServiceImpl();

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
    public TableColumn<AllocatedPartsDTO, String> colPartId;
    public TableColumn<AllocatedPartsDTO, String> colPartName;
    public TableColumn<AllocatedPartsDTO, Integer> colQuantity;
    public TableColumn<AllocatedPartsDTO, Double> colUnitPrice;
    public TableColumn<AllocatedPartsDTO, Double> colTotal;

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

        if (cmbRepairId.getValue() == null) {
            showAlert(Alert.AlertType.WARNING,
                    "Please select Repair ID!");
            return;
        }

        String repairId = String.valueOf(cmbRepairId.getValue());

        RepairDTO repairDTO = service.searchRepairDetails(repairId);

        if (repairDTO != null) {

            txtCustomer.setText(repairDTO.getCustomerName());
            txtDevice.setText(repairDTO.getDeviceType());
            txtRepairStatus.setText(repairDTO.getStatus());

        } else {

            showAlert(Alert.AlertType.WARNING,
                    "Repair details not found!");
        }
    }



    public void loadSparePartsDetails(ActionEvent actionEvent) {

        if (cmbPartId.getValue() == null) {
            showAlert(Alert.AlertType.WARNING,
                    "Please select Spare Part ID!");
            return;
        }

        String partId = String.valueOf(cmbPartId.getValue());

        SparePartsDTO sparePartsDTO = service.searchPartsDetails(partId);

        if (sparePartsDTO != null) {

            txtPartName.setText(sparePartsDTO.getPartName());

            txtAvailableQuantity.setText(
                    String.valueOf(sparePartsDTO.getStockQuantity())
            );

            txtUnitPrice.setText(
                    String.valueOf(sparePartsDTO.getUnitPrice())
            );

        } else {

            showAlert(Alert.AlertType.WARNING,
                    "Spare Part not found!");
        }
    }



    public void addPart(ActionEvent actionEvent) {

        if (cmbRepairId.getValue() == null) {
            showAlert(Alert.AlertType.WARNING,
                    "Please select Repair ID!");
            return;
        }

        if (cmbPartId.getValue() == null) {
            showAlert(Alert.AlertType.WARNING,
                    "Please select Spare Part ID!");
            return;
        }

        if (txtPartName.getText().trim().isEmpty()
                || txtAvailableQuantity.getText().trim().isEmpty()
                || txtUnitPrice.getText().trim().isEmpty()
                || txtAllocateQuantity.getText().trim().isEmpty()) {

            showAlert(Alert.AlertType.WARNING,
                    "Please fill all Spare Part details!");
            return;
        }

        try {

            int availableQuantity = Integer.parseInt(
                    txtAvailableQuantity.getText().trim()
            );

            int quantity = Integer.parseInt(
                    txtAllocateQuantity.getText().trim()
            );

            double unitPrice = Double.parseDouble(
                    txtUnitPrice.getText().trim()
            );

            if (quantity <= 0) {
                showAlert(Alert.AlertType.WARNING,
                        "Allocate Quantity must be greater than zero!");
                return;
            }

            if (quantity > availableQuantity) {
                showAlert(Alert.AlertType.WARNING,
                        "Insufficient Spare Part Quantity!");
                return;
            }

            if (unitPrice < 0) {
                showAlert(Alert.AlertType.WARNING,
                        "Unit Price cannot be negative!");
                return;
            }

            AllocatedPartsDTO allocatedPartsDTO =
                    new AllocatedPartsDTO();

            allocatedPartsDTO.setRepairId(
                    String.valueOf(cmbRepairId.getValue())
            );

            allocatedPartsDTO.setPartId(
                    String.valueOf(cmbPartId.getValue())
            );

            allocatedPartsDTO.setPartName(
                    txtPartName.getText().trim()
            );

            double total = quantity * unitPrice;

            allocatedPartsDTO.setQuantity(quantity);
            allocatedPartsDTO.setUnitPrice(unitPrice);
            allocatedPartsDTO.setTotal(total);

            boolean isAdded = service.addAllocatedParts(allocatedPartsDTO);

            if (isAdded) {

                tblAllocatedParts.getItems().add(allocatedPartsDTO);

                calculateTotal();

                showAlert(Alert.AlertType.INFORMATION,
                        "Spare Part Added Successfully!");

                cmbPartId.setValue(null);
                txtPartName.clear();
                txtAvailableQuantity.clear();
                txtUnitPrice.clear();
                txtAllocateQuantity.clear();

            } else {

                showAlert(Alert.AlertType.ERROR,
                        "Failed to add Spare Part!");
            }

        } catch (NumberFormatException e) {

            showAlert(Alert.AlertType.WARNING,
                    "Please enter valid Quantity and Unit Price!");
        }
    }


    public void removePart(ActionEvent actionEvent) {

        AllocatedPartsDTO selectedPart =
                tblAllocatedParts.getSelectionModel().getSelectedItem();

        if (selectedPart == null) {
            showAlert(Alert.AlertType.WARNING,
                    "Please select a Spare Part to remove!");
            return;
        }

        tblAllocatedParts.getItems().remove(selectedPart);

        calculateTotal();

        showAlert(Alert.AlertType.INFORMATION,
                "Spare Part removed from the table!");
    }


    public void clearFields(ActionEvent actionEvent) {

        cmbRepairId.setValue(null);
        cmbPartId.setValue(null);

        txtCustomer.clear();
        txtDevice.clear();
        txtRepairStatus.clear();

        txtPartName.clear();
        txtAvailableQuantity.clear();
        txtUnitPrice.clear();
        txtAllocateQuantity.clear();

        tblAllocatedParts.getItems().clear();

        lblTotalAmount.setText("LKR 0.00");
    }



    private void calculateTotal() {

        double grandTotal = 0;

        for (AllocatedPartsDTO allocatedPartsDTO :
                tblAllocatedParts.getItems()) {

            grandTotal += allocatedPartsDTO.getTotal();
        }

        lblTotalAmount.setText(
                String.format("LKR %.2f", grandTotal)
        );
    }


    public void allocateParts(ActionEvent actionEvent) {

        if (cmbRepairId.getValue() == null) {
            showAlert(Alert.AlertType.WARNING,
                    "Please select Repair ID!");
            return;
        }

        if (tblAllocatedParts.getItems().isEmpty()) {
            showAlert(Alert.AlertType.WARNING,
                    "No Spare Parts Added!");
            return;
        }

        String repairId = String.valueOf(cmbRepairId.getValue());

        double grandTotal = 0;

        for (AllocatedPartsDTO allocatedPartsDTO :
                tblAllocatedParts.getItems()) {

            grandTotal += allocatedPartsDTO.getTotal();
        }


        for (AllocatedPartsDTO allocatedPartsDTO :
                tblAllocatedParts.getItems()) {

            boolean result = service.reducestock(
                    allocatedPartsDTO.getPartId(),
                    allocatedPartsDTO.getQuantity()
            );

            if (!result) {

                showAlert(Alert.AlertType.ERROR,
                        "Stock reduction failed for Part ID: "
                                + allocatedPartsDTO.getPartId());

                return;
            }
        }



        RepairAllocationDTO allocationDTO =
                new RepairAllocationDTO();

        allocationDTO.setRepairId(repairId);
        allocationDTO.setGrandTotal(grandTotal);
        allocationDTO.setAllocatedDate(LocalDate.now());

        boolean saved = service.saveAllocation(allocationDTO);

        if (saved) {

            lblTotalAmount.setText(
                    String.format("LKR %.2f", grandTotal)
            );

            showAlert(Alert.AlertType.INFORMATION,
                    "Spare Parts Allocated Successfully!");

        } else {

            showAlert(Alert.AlertType.ERROR,
                    "Grand Total Save Failed!");
        }
    }



    private void showAlert(Alert.AlertType alertType, String message) {

        Alert alert = new Alert(alertType);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }



    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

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

        colTotal.setCellValueFactory(
                new PropertyValueFactory<>("total")
        );

        getRepairId();
        getSparePartsId();

        lblTotalAmount.setText("LKR 0.00");
    }


    public void getRepairId() {

        cmbRepairId.getItems().clear();

        List<String> getRepair = service.getRepairId();

        if (getRepair != null) {
            cmbRepairId.getItems().addAll(getRepair);
        }
    }



    public void getSparePartsId() {

        cmbPartId.getItems().clear();

        List<String> getPart = service.getSparePartId();

        if (getPart != null) {
            cmbPartId.getItems().addAll(getPart);
        }
    }



    public void logout(ActionEvent actionEvent) {

    }
}
