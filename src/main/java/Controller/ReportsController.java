package Controller;

import Scene.SceneManager;
import javafx.event.ActionEvent;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.PieChart;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class ReportsController {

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
    public DatePicker dpFromDate;
    public DatePicker dpToDate;
    public Label lblReportPeriod;
    public Label lblCompletedRepairs;
    public Label lblTotalRevenue;
    public Label lblAverageRevenue;
    public PieChart chartRepairStatus;
    public BarChart chartRevenue;
    public Label lblLowStockCount;
    public TableView tblLowStock;
    public TableColumn colPartId;
    public TableColumn colPartName;
    public TableColumn colCategory;
    public TableColumn colAvailableStock;
    public TableColumn colReorderLevel;
    public TableColumn colStockStatus;

    public void generateReport(ActionEvent actionEvent) {
    }

    public void resetReport(ActionEvent actionEvent) {
    }
}
