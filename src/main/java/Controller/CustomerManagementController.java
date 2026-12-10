package Controller;

import Scene.SceneManager;
import Service.CustomerService;
import Service.Impl.CustomerServiceImpl;
import dto.CustomerDTO;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.HBox;

import java.net.URL;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;

public class CustomerManagementController implements Initializable {

    CustomerService service=new CustomerServiceImpl();

    public TextField txtCustomerId;
    public TextField txtFullName;
    public TextField txtEmail;
    public TextField txtPhone;
    public TextArea txtAddress;
    public TextField txtSearch;
    public TableView<CustomerDTO> tblCustomers;
    public TableColumn<CustomerDTO,String> colCustomerId;
    public TableColumn<CustomerDTO,String> colFullName;
    public TableColumn<CustomerDTO,String> colEmail;
    public TableColumn<CustomerDTO,String> colPhone;
    public TableColumn<CustomerDTO,String> colAddress;
    public TableColumn<CustomerDTO,Void> colAction;
    public Label lblCustomerCount;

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


    public void generateCustomerId(ActionEvent actionEvent) {

        String id=service.generateCustomerId();
        txtCustomerId.setText(id);
    }

    public void addCustomer(ActionEvent actionEvent) {

        if (txtCustomerId.getText().isBlank()||
            txtEmail.getText().isBlank()||
            txtFullName.getText().isBlank()||
            txtPhone.getText().isBlank()||
            txtAddress.getText().isBlank()){

            new Alert(
                    Alert.AlertType.WARNING,
                    "Please fill all fields!"
            ).showAndWait();

            return;
        }
        CustomerDTO customerDTO=new CustomerDTO();
        customerDTO.setCustomerId((txtCustomerId.getText()));
        customerDTO.setName(txtFullName.getText().trim());
        customerDTO.setEmail(txtEmail.getText().trim());
        customerDTO.setAdress(txtAddress.getText().trim());
        customerDTO.setPhoneNumber(txtPhone.getText().trim());
        boolean isAdded=service.addCustomer(customerDTO);
        if (isAdded){
            new Alert(Alert.AlertType.WARNING, "New Customer added Successfully!").showAndWait();
        }else {
            new Alert(Alert.AlertType.WARNING, "Failed to add Customer").showAndWait();

        }

        loadCustomers();

        txtCustomerId.clear();
        txtFullName.clear();
        txtEmail.clear();
        txtPhone.clear();
        txtAddress.clear();
    }

    public void clearFields(ActionEvent actionEvent) {
        txtCustomerId.clear();
        txtFullName.clear();
        txtEmail.clear();
        txtPhone.clear();
        txtAddress.clear();
    }

    public void searchCustomers(KeyEvent keyEvent) {
    }

    public void btnLogoutOnAction(ActionEvent actionEvent) {

    }

    private void loadCustomers(){
        List<CustomerDTO> customerList=service.getAllCustomers();
        tblCustomers.getItems().addAll(customerList);
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        colCustomerId.setCellValueFactory(new PropertyValueFactory<>("CustomerId"));
        colFullName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colPhone.setCellValueFactory(new PropertyValueFactory<>("phoneNumber"));
        colAddress.setCellValueFactory(new PropertyValueFactory<>("adress"));
        loadCustomers();
        addActionButtons();
    }

    private void addActionButtons(){
        colAction.setCellFactory(param -> new TableCell<>(){
                    private final Button btnUpdate=new Button("✎");
                    private  final Button btnDelete=new Button("🗑");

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
                            CustomerDTO customer=getTableView().getItems().get(getIndex());
                           updateCustomer(customer);
                        }
                );
                btnDelete.setOnAction(
                        actionEvent -> {
                            CustomerDTO customer=getTableView().getItems().get(getIndex());
                            deleteCustomer(customer);
                        }
                );

            }
            public void  updateItem(Void item,boolean empty){
                super.updateItem(item,empty);

                if (empty){
                    setGraphic(null);
                }else {
                    HBox buttons=new HBox(8,btnUpdate,btnDelete);
                    buttons.setAlignment(Pos.CENTER);
                    setGraphic(buttons);
                }
            }




                }
        );
    }
    private void updateCustomer(CustomerDTO customerDTO){
        txtCustomerId.setText(customerDTO.getCustomerId());
        txtFullName.setText(customerDTO.getName());
        txtEmail.setText(customerDTO.getEmail());
        txtPhone.setText(customerDTO.getPhoneNumber());
        txtAddress.setText(customerDTO.getAdress());
    }
    private void deleteCustomer(CustomerDTO customerDTO){
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Delete Customer");
        alert.setHeaderText("Delete Customer?");
        alert.setContentText("Are you sure you want to delete this customer?");

        Optional<ButtonType> result= alert.showAndWait();

    }
}
