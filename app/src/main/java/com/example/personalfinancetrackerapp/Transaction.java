package com.example.personalfinancetrackerapp;

public class Transaction {
    private int id;
    private String amount;
    private String category;
    private String date;
    private String type; // "Income" hoặc "Expense"

    public Transaction(int id, String amount, String category, String date, String type) {
        this.id = id;
        this.amount = amount;
        this.category = category;
        this.date = date;
        this.type = type;
    }//Dùng khi lấy dữ liệu từ database, vì lúc này đã có id

    // Constructor không có ID (dùng khi thêm mới)
    public Transaction(String amount, String category, String date, String type) {
        this.amount = amount;
        this.category = category;
        this.date = date;
        this.type = type;
    }




    // Getter và Setter, Cho phép truy cập và thay đổi giá trị các trường dữ liệu, Dùng bởi các Activity hoặc Adapter để hiển thị và xử lý
    public int getId() { return id; }
    public String getAmount() { return amount; }
    public String getCategory() { return category; }
    public String getDate() { return date; }
    public String getType() { return type; }

    public void setId(int id) { this.id = id; }
    public void setAmount(String amount) { this.amount = amount; }
    public void setCategory(String category) { this.category = category; }
    public void setDate(String date) { this.date = date; }
    public void setType(String type) { this.type = type; }

    @Override
    public String toString() {
        return "Transaction{" +
                "id=" + id +
                ", amount='" + amount + '\'' +
                ", category='" + category + '\'' +
                ", date='" + date + '\'' +
                ", type='" + type + '\'' +
                '}';
    }
}