package controller;

import dao.ExpenseDAO;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import model.Expense;

public class ExpenseController {

    // =========================
    // FORM (ExpenseForm.fxml)
    // =========================
    @FXML private DatePicker datePicker;
    @FXML private TextField descField;
    @FXML private TextField amountField;

    // =========================
    // TABLE (ExpenseTable.fxml)
    // =========================
    @FXML private TableView<Expense> table;
    @FXML private TableColumn<Expense, Integer> idCol;
    @FXML private TableColumn<Expense, String> descCol;
    @FXML private TableColumn<Expense, Double> amountCol;
    @FXML private TableColumn<Expense, Object> dateCol;

    private final ExpenseDAO dao = new ExpenseDAO();

    // =========================
    // INITIALIZE
    // =========================
    @FXML
    public void initialize() {

        // Only runs when ExpenseTable.fxml is loaded
        if (table != null) {

            idCol.setCellValueFactory(c ->
                new javafx.beans.property.SimpleIntegerProperty(
                    c.getValue().getId()).asObject());

            descCol.setCellValueFactory(c ->
                new javafx.beans.property.SimpleStringProperty(
                    c.getValue().getDescription()));

            amountCol.setCellValueFactory(c ->
                new javafx.beans.property.SimpleDoubleProperty(
                    c.getValue().getAmount()).asObject());

            dateCol.setCellValueFactory(c ->
                new javafx.beans.property.SimpleObjectProperty<>(
                    c.getValue().getDate()));

            table.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldVal, newVal) -> {
                    if (newVal != null && descField != null) {
                        if (datePicker != null)
                            datePicker.setValue(newVal.getDate());
                        descField.setText(newVal.getDescription());
                        amountField.setText(
                            String.valueOf(newVal.getAmount()));
                    }
                });

            loadExpenses();
        }
    }

    // =========================
    // ADD
    // =========================
    @FXML
    public void saveExpense() {
        try {
            if (datePicker.getValue() == null ||
                descField.getText().isEmpty() ||
                amountField.getText().isEmpty()) {
                alert("All fields are required!");
                return;
            }

            double amount;
            try {
                amount = Double.parseDouble(amountField.getText());
            } catch (NumberFormatException e) {
                alert("Amount must be a number!");
                return;
            }

            dao.insertExpense(
                datePicker.getValue(),
                descField.getText(),
                amount
            );

            alert("Expense added successfully!");

            // Redirect to Dashboard
            Stage currentStage =
                (Stage) datePicker.getScene().getWindow();
            currentStage.close();

            Stage dashboard = new Stage();
            dashboard.setScene(new Scene(
                FXMLLoader.load(
                    getClass().getResource("/view/Dashboard.fxml")
                )
            ));
            dashboard.setTitle("Dashboard");
            dashboard.show();

        } catch (Exception e) {
            e.printStackTrace();
            alert("Error saving expense!");
        }
    }

    // =========================
    // UPDATE
    // =========================
    @FXML
    public void updateExpense() {
        try {
            if (table == null) return;

            Expense e = table.getSelectionModel().getSelectedItem();
            if (e == null) {
                alert("Select an expense to update");
                return;
            }

            dao.updateExpense(
                e.getId(),
                descField.getText(),
                Double.parseDouble(amountField.getText())
            );

            loadExpenses();
            clear();

        } catch (Exception ex) {
            ex.printStackTrace();
            alert("Update failed!");
        }
    }

    // =========================
    // DELETE
    // =========================
    @FXML
    public void deleteExpense() {
        try {
            if (table == null) return;

            Expense e = table.getSelectionModel().getSelectedItem();
            if (e == null) {
                alert("Select an expense to delete");
                return;
            }

            dao.deleteExpense(e.getId());
            loadExpenses();
            clear();

        } catch (Exception ex) {
            ex.printStackTrace();
            alert("Delete failed!");
        }
    }

    // =========================
    // HELPERS
    // =========================
    private void loadExpenses() {
        try {
            table.setItems(
                FXCollections.observableArrayList(
                    dao.getAllExpenses()));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void clear() {
        if (datePicker != null) datePicker.setValue(null);
        if (descField != null) descField.clear();
        if (amountField != null) amountField.clear();
    }

    private void alert(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }
}
