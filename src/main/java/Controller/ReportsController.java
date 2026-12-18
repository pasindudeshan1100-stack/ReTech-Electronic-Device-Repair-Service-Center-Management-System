
package Controller;

import Scene.SceneManager;
import Service.Impl.ReportServiceImpl;
import Service.Reportservice;
import entity.PaymentEntity;
import entity.SparePartsEntity;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.TreeMap;

public class ReportsController implements Initializable {

    // Navigation

    @FXML
    public void dashboardOnAction(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/MainDashboard.fxml");
    }

    @FXML
    public void customerOnAction(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/CustomerManagement.fxml");
    }

    @FXML
    public void deviceIntakeOnAction(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/RepairRegistration.fxml");
    }

    @FXML
    public void repairManagementOnAction(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/RepairManagement.fxml");
    }

    @FXML
    public void sparePartsOnAction(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/SparePartsManagement.fxml");
    }

    @FXML
    public void partsAllocationOnAction(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/RepairPartsAllocation.fxml");
    }

    @FXML
    public void PayementOnAction(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/Payement.fxml");
    }

    @FXML
    public void repairHistoryOnAction(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/RepairHistory.fxml");
    }

    @FXML
    public void reportsOnAction(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/Reports.fxml");
    }

    @FXML
    public void logOutOnAction(ActionEvent actionEvent) {
        // Add your existing logout navigation here.
    }


    // FXML Components

    @FXML
    private DatePicker dpFromDate;

    @FXML
    private DatePicker dpToDate;

    @FXML
    private Label lblReportPeriod;

    @FXML
    private Label lblCompletedRepairs;

    @FXML
    private Label lblTotalRevenue;

    @FXML
    private Label lblAverageRevenue;

    @FXML
    private PieChart chartRepairStatus;

    @FXML
    private BarChart<String, Number> chartRevenue;

    @FXML
    private Label lblLowStockCount;

    @FXML
    private TableView<SparePartsEntity> tblLowStock;

    @FXML
    private TableColumn<SparePartsEntity, String> colPartId;

    @FXML
    private TableColumn<SparePartsEntity, String> colPartName;

    @FXML
    private TableColumn<SparePartsEntity, String> colCategory;

    @FXML
    private TableColumn<SparePartsEntity, Integer> colAvailableStock;

    @FXML
    private TableColumn<SparePartsEntity, Integer> colReorderLevel;

    @FXML
    private TableColumn<SparePartsEntity, String> colStockStatus;


    // Service

    private final Reportservice reportsService =
            new ReportServiceImpl();


    // Date Formatters

    private final DateTimeFormatter dateFormatter =
            DateTimeFormatter.ofPattern("yyyy-MM-dd");

    private final DateTimeFormatter chartDateFormatter =
            DateTimeFormatter.ofPattern("yyyy-MM-dd");


    // Initialize

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        initializeLowStockTable();

        LocalDate today = LocalDate.now();

        dpFromDate.setValue(today.withDayOfMonth(1));
        dpToDate.setValue(today);

        loadLowStockParts();

        generateReport(null);
    }


    // Initialize Low Stock Table

    private void initializeLowStockTable() {

        colPartId.setCellValueFactory(
                new PropertyValueFactory<>("partId")
        );

        colPartName.setCellValueFactory(
                new PropertyValueFactory<>("partName")
        );

        colCategory.setCellValueFactory(
                new PropertyValueFactory<>("category")
        );

        colAvailableStock.setCellValueFactory(
                new PropertyValueFactory<>("stockQuantity")
        );

        colReorderLevel.setCellValueFactory(
                new PropertyValueFactory<>("minimumStockLevel")
        );

        colStockStatus.setCellValueFactory(cellData -> {

            SparePartsEntity part = cellData.getValue();

            Integer stock = part.getStockQuantity();
            Integer minimum = part.getMinimumStockLevel();

            String status;

            if (stock == null || minimum == null) {
                status = "Unknown";
            } else if (stock <= 0) {
                status = "Out of Stock";
            } else {
                status = "Low Stock";
            }

            return new SimpleStringProperty(status);
        });

        colAvailableStock.setStyle("-fx-alignment: CENTER;");
        colReorderLevel.setStyle("-fx-alignment: CENTER;");
        colStockStatus.setStyle("-fx-alignment: CENTER;");
    }


    // Load Low Stock Parts

    private void loadLowStockParts() {

        try {

            List<SparePartsEntity> parts =
                    reportsService.getLowStockParts();

            ObservableList<SparePartsEntity> data =
                    FXCollections.observableArrayList();

            if (parts != null) {
                data.addAll(parts);
            }

            tblLowStock.setItems(data);

            lblLowStockCount.setText(data.size() + " Items");

        } catch (Exception e) {

            e.printStackTrace();

            showAlert(
                    Alert.AlertType.ERROR,
                    "Low Stock Report",
                    "Unable to load low stock spare parts.\n"
                            + e.getMessage()
            );
        }
    }


    // Generate Report

    @FXML
    public void generateReport(ActionEvent actionEvent) {

        LocalDate fromDate = dpFromDate.getValue();
        LocalDate toDate = dpToDate.getValue();

        if (fromDate == null || toDate == null) {

            showAlert(
                    Alert.AlertType.WARNING,
                    "Date Required",
                    "Please select From Date and To Date."
            );

            return;
        }

        if (fromDate.isAfter(toDate)) {

            showAlert(
                    Alert.AlertType.WARNING,
                    "Invalid Date Range",
                    "From Date cannot be greater than To Date."
            );

            return;
        }

        try {

            lblReportPeriod.setText(
                    fromDate.format(dateFormatter)
                            + "  to  "
                            + toDate.format(dateFormatter)
            );

            loadSummary(fromDate, toDate);

            loadRepairStatusChart(fromDate, toDate);

            loadRevenueChart(fromDate, toDate);

        } catch (Exception e) {

            e.printStackTrace();

            showAlert(
                    Alert.AlertType.ERROR,
                    "Report Error",
                    "Unable to generate report.\n"
                            + e.getMessage()
            );
        }
    }


    // Load Summary

    private void loadSummary(
            LocalDate fromDate,
            LocalDate toDate) {

        Long completedRepairs =
                reportsService.getCompletedRepairCount(
                        fromDate, toDate
                );

        Double totalRevenue =
                reportsService.getTotalRevenue(
                        fromDate, toDate
                );

        if (completedRepairs == null) {
            completedRepairs = 0L;
        }

        if (totalRevenue == null) {
            totalRevenue = 0.0;
        }

        double averageRevenue =
                completedRepairs == 0
                        ? 0.0
                        : totalRevenue / completedRepairs;

        lblCompletedRepairs.setText(
                String.valueOf(completedRepairs)
        );

        lblTotalRevenue.setText(
                String.format("LKR %,.2f", totalRevenue)
        );

        lblAverageRevenue.setText(
                String.format("LKR %,.2f", averageRevenue)
        );
    }


    // Load Repair Status Chart

    private void loadRepairStatusChart(
            LocalDate fromDate,
            LocalDate toDate) {

        Map<String, Long> statusCounts =
                reportsService.getRepairStatusCounts(
                        fromDate, toDate
                );

        ObservableList<PieChart.Data> pieData =
                FXCollections.observableArrayList();

        if (statusCounts != null) {

            for (Map.Entry<String, Long> entry :
                    statusCounts.entrySet()) {

                Long count = entry.getValue();

                if (count == null || count <= 0) {
                    continue;
                }

                pieData.add(
                        new PieChart.Data(
                                entry.getKey() + " (" + count + ")",
                                count
                        )
                );
            }
        }

        chartRepairStatus.setData(pieData);

        chartRepairStatus.setTitle(
                "Repair Status Distribution"
        );

        chartRepairStatus.setLabelsVisible(true);
        chartRepairStatus.setLegendVisible(true);
    }


    // Load Revenue Chart

    private void loadRevenueChart(
            LocalDate fromDate,
            LocalDate toDate) {

        List<PaymentEntity> payments =
                reportsService.getPaymentsBetween(
                        fromDate, toDate
                );

        // TreeMap automatically sorts dates

        Map<LocalDate, Double> dailyRevenue =
                new TreeMap<>();

        if (payments != null) {

            for (PaymentEntity payment : payments) {

                if (payment == null ||
                        payment.getInvoiceDate() == null) {
                    continue;
                }

                LocalDate invoiceDate =
                        payment.getInvoiceDate();

                Double amount = payment.getFullPayment();

                if (amount == null) {
                    amount = 0.0;
                }

                dailyRevenue.put(
                        invoiceDate,
                        dailyRevenue.getOrDefault(invoiceDate, 0.0)
                                + amount
                );
            }
        }

        XYChart.Series<String, Number> series =
                new XYChart.Series<>();

        series.setName("Revenue");

        for (Map.Entry<LocalDate, Double> entry :
                dailyRevenue.entrySet()) {

            String dateLabel =
                    entry.getKey().format(chartDateFormatter);

            series.getData().add(
                    new XYChart.Data<>(
                            dateLabel,
                            entry.getValue()
                    )
            );
        }

        chartRevenue.getData().clear();

        if (!series.getData().isEmpty()) {
            chartRevenue.getData().add(series);
        }

        chartRevenue.setTitle("Daily Revenue Summary");
    }


    // Reset Report

    @FXML
    public void resetReport(ActionEvent actionEvent) {

        LocalDate today = LocalDate.now();

        dpFromDate.setValue(today.withDayOfMonth(1));
        dpToDate.setValue(today);

        generateReport(null);

        loadLowStockParts();
    }


    // Alert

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
