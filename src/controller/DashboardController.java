package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class DashboardController {

    @FXML
    public void openExpenseForm(ActionEvent event) {
        load(event, "/view/ExpenseForm.fxml", "Add Expense");
    }

    @FXML
    public void openExpenseTable(ActionEvent event) {
        load(event, "/view/ExpenseTable.fxml", "Expenses");
    }

    private void load(ActionEvent event, String fxml, String title) {
        try {
            Stage stage =
                (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(
                FXMLLoader.load(getClass().getResource(fxml))));
            stage.setTitle(title);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
