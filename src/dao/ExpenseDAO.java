package dao;

import model.Expense;
import util.DBConnection;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class ExpenseDAO {

    // =========================
    // CREATE
    // =========================
    public void insertExpense(LocalDate date, String desc, double amount) throws Exception {

        String sql = "INSERT INTO expense (expense_date, description, amount) VALUES (?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDate(1, Date.valueOf(date));
            ps.setString(2, desc);
            ps.setDouble(3, amount);
            ps.executeUpdate();
        }
    }

    // =========================
    // READ
    // =========================
    public ArrayList<Expense> getAllExpenses() throws Exception {

        ArrayList<Expense> list = new ArrayList<>();
        String sql = "SELECT * FROM expense ORDER BY expense_date DESC";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Expense(
                    rs.getInt("expense_id"),
                    rs.getDate("expense_date").toLocalDate(),
                    rs.getString("description"),
                    rs.getDouble("amount")
                ));
            }
        }
        return list;
    }

    // =========================
    // UPDATE
    // =========================
    public void updateExpense(int id, String desc, double amount) throws Exception {

        String sql = "UPDATE expense SET description=?, amount=? WHERE expense_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, desc);
            ps.setDouble(2, amount);
            ps.setInt(3, id);
            ps.executeUpdate();
        }
    }

    // =========================
    // DELETE
    // =========================
    public void deleteExpense(int id) throws Exception {

        String sql = "DELETE FROM expense WHERE expense_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
