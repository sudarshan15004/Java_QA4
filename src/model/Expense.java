package model;

import java.time.LocalDate;

public class Expense {
    private int id;
    private LocalDate date;
    private String description;
    private double amount;

    public Expense(int id, LocalDate date, String desc, double amt) {
        this.id = id;
        this.date = date;
        this.description = desc;
        this.amount = amt;
    }

    public int getId() { return id; }
    public LocalDate getDate() { return date; }
    public String getDescription() { return description; }
    public double getAmount() { return amount; }
}
