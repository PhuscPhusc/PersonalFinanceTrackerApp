package com.example.personalfinancetrackerapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class GenerateReportActivity extends AppCompatActivity {

    TextView textViewExpense, textViewIncome, textViewBalance;
    Button buttonBack;
    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_generate_report);

        // Ánh xạ
        textViewExpense = findViewById(R.id.textViewExpense);
        textViewIncome = findViewById(R.id.textViewIncome);
        textViewBalance = findViewById(R.id.textViewBalance);
        buttonBack = findViewById(R.id.buttonBack);

        dbHelper = new DBHelper(this);

        // Lấy danh sách giao dịch
        ArrayList<Transaction> transactions = dbHelper.getAllTransaction();
        //Dùng DBHelper để lấy danh sách tất cả giao dịch lưu trong cơ sở dữ liệu (transactions).

        double totalIncome = 0;
        double totalExpense = 0;

        for (Transaction t : transactions) {
            double amount = Double.parseDouble(t.getAmount());//Chuyển chuỗi amount thành double bằng Double.parseDouble()
            if (t.getType().equalsIgnoreCase("Income")) {//Nếu là "Income" → cộng vào totalIncome vầ ngược lại
                totalIncome += amount;
            } else {
                totalExpense += amount;
            }
        }

        double balance = totalIncome - totalExpense;

        // Hiển thị lên giao diện
        textViewExpense.setText("Expense: $" + totalExpense);
        textViewIncome.setText("Income: $" + totalIncome);
        textViewBalance.setText("Balance: $" + balance);
        //Các số liệu sẽ được gán vào TextView tương ứng.

        // Nút quay lại
        buttonBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish(); // quay lại màn trước đó
            }
        });
    }
}
