package Controller;

import Scene.SceneManager;
import Service.Impl.RepairRegistrationServiceImpl;
import Service.RepairRegistrationService;
import dto.CustomerDTO;
import dto.RepairDTO;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class RepairManagementController implements Initializable {

    RepairRegistrationService service=new RepairRegistrationServiceImpl();
    public TextField txtSearch;
    public ComboBox cmbStatusFilter;
    public TableView<RepairDTO> tblRepairs;
    public TableColumn<RepairDTO,String> colRepairId;
    public TableColumn<RepairDTO,String> colCustomer;
    public TableColumn<RepairDTO,String> colDevice;
    public TableColumn<RepairDTO,String> colTechnician;
    public TableColumn<RepairDTO,String> colReceivedDate;
    public TableColumn<RepairDTO,String> colEstimatedDate;
    public TableColumn<RepairDTO,String> colStatus;
    public TableColumn <RepairDTO,Void>colAction;
    public TextField txtRepairId;
    public TextField txtCustomer;
    public TextField txtDevice;
    public TextField txtTechnician;
    public TextArea txtDiagnosis;
    public TextArea txtTechnicianNotes;
    public TextField txtServiceCharge;
    public ComboBox<String> cmbRepairStatus;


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

    public void searchRepair(ActionEvent actionEvent) {
    }

    public void clearSearch(ActionEvent actionEvent) {
    }

    public void clearDetails(ActionEvent actionEvent) {
    }

    public void updateRepair(ActionEvent actionEvent) {
        if (txtRepairId.getText().isEmpty()) {
            showAlert(Alert.AlertType.WARNING,
                    "Validation Error",
                    "Please select a repair.");
            return;
        }

        if (cmbRepairStatus.getValue() == null) {
            showAlert(Alert.AlertType.WARNING,
                    "Validation Error",
                    "Please select a status.");
            return;
        }

        RepairDTO repairDTO = new RepairDTO();

        repairDTO.setRepairId(txtRepairId.getText());
        repairDTO.setStatus(cmbRepairStatus.getValue());

        boolean isUpdated = service.updateRepair(repairDTO);

        if (isUpdated) {
            showAlert(Alert.AlertType.INFORMATION,
                    "Success",
                    "Repair status updated successfully.");

            loadRepairDetails();
            clearDetails(null);

        } else {
            showAlert(Alert.AlertType.ERROR,
                    "Update Failed",
                    "Unable to update repair status.");
        }
        loadRepairDetails();
    }

    public void logout(ActionEvent actionEvent) {
    }


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        colRepairId.setCellValueFactory(new PropertyValueFactory<>("RepairId"));
        colCustomer.setCellValueFactory(new PropertyValueFactory<>("customerName"));
        colDevice.setCellValueFactory(new PropertyValueFactory<>("deviceType"));
        colTechnician.setCellValueFactory(new PropertyValueFactory<>("technician"));
        colReceivedDate.setCellValueFactory(new PropertyValueFactory<>("receivedDate"));
        colEstimatedDate.setCellValueFactory(new PropertyValueFactory<>("estimatedCompletionDate"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("Status"));
       addActionButtons();
       loadRepairDetails();

        cmbRepairStatus.getItems().addAll(
                "Received",
                "Diagnosing",
                "In Progress",
                "Ready for Collection",
                "Collected",
                "Cancelled"
        );

    }

    private void addActionButtons() {
        colAction.setCellFactory(param ->new TableCell<>() {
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
                                    RepairDTO repair = getTableView().getItems().get(getIndex());
                                    updateRepair(repair);
                                }
                        );
                        btnDelete.setOnAction(
                                actionEvent -> {
                                    RepairDTO repairDTO = getTableView().getItems().get(getIndex());
                                    deleteRepair(repairDTO);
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

   private  void updateRepair(RepairDTO repairDTO){
        txtRepairId.setText(repairDTO.getRepairId());
        txtCustomer.setText(repairDTO.getCustomerName());
        txtDevice.setText(repairDTO.getDeviceType());
        txtTechnician.setText(repairDTO.getTechnician());
        cmbRepairStatus.setValue(repairDTO.getStatus());
   }
   private  void deleteRepair(RepairDTO repairDTO){
       Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);

       confirmation.setTitle("Delete Repair");

       confirmation.setHeaderText("Delete Repair " + repairDTO.getRepairId());

       confirmation.setContentText(
               "Are you sure you want to delete this repair?"
       );

       confirmation.showAndWait().ifPresent(response -> {

           if (response == ButtonType.OK) {

               boolean isDeleted =
                       service.deleteRepair(repairDTO.getRepairId());

               if (isDeleted) {

                   showAlert(
                           Alert.AlertType.INFORMATION,
                           "Success",
                           "Repair deleted successfully."
                   );

                   loadRepairDetails();

                   clearDetails(null);

               } else {

                   showAlert(
                           Alert.AlertType.ERROR,
                           "Delete Failed",
                           "Unable to delete repair."
                   );
               }
           }
       });
       loadRepairDetails();
   }
    private void loadRepairDetails(){
        List<RepairDTO> repairList=service.getAllRepairDetails();
        tblRepairs.getItems().addAll(repairList);
    }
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
