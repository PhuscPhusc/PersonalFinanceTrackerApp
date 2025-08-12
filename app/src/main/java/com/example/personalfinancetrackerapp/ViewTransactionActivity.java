package com.example.personalfinancetrackerapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class ViewTransactionActivity extends AppCompatActivity {

    ListView listViewTransactions;
    Button buttonDelete, buttonEdit, buttonExit;
    DBHelper dbHelper;
    TransactionAdapter adapter;
    ArrayList<Transaction> transactionList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_transaction);

        // Ánh xạ view
        listViewTransactions = findViewById(R.id.listViewTransactions);
        buttonDelete = findViewById(R.id.buttonDelete);
        buttonEdit = findViewById(R.id.buttonEdit);
        buttonExit = findViewById(R.id.buttonExitView);


        // DB, Khởi tạo database + lấy dữ liệu
        dbHelper = new DBHelper(this);
        transactionList = dbHelper.getAllTransaction();

        // Adapter, Tạo adapter và gán vào ListView
        adapter = new TransactionAdapter(this, transactionList);
        listViewTransactions.setAdapter(adapter);

        // Nút Xóa
        buttonDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Transaction selected = adapter.getSelectedTransaction();
                if (selected == null) { //Nếu chưa chọn dòng nào, thông báo lỗi.
                    Toast.makeText(ViewTransactionActivity.this, "Please select a transaction to delete", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Gọi hàm xóa (chưa có – bạn cần thêm vào DBHelper)
                int result = dbHelper.deleteTransaction(selected.getId());
                if (result > 0) {
                    Toast.makeText(ViewTransactionActivity.this, "Deleted", Toast.LENGTH_SHORT).show();
                    transactionList.clear();
                    transactionList.addAll(dbHelper.getAllTransaction());
                    adapter.notifyDataSetChanged();
                } else {
                    Toast.makeText(ViewTransactionActivity.this, "Delete failed", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Nút Sửa
        buttonEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) { //Kiểm tra xem có giao dịch được chọn chưa.
                Transaction selected = adapter.getSelectedTransaction();
                if (selected == null) {
                    Toast.makeText(ViewTransactionActivity.this, "Please select a transaction to edit", Toast.LENGTH_SHORT).show();
                    return;
                }

                //Nếu có, chuyển sang AddTransactionActivity, truyền dữ liệu qua Intent
                Intent intent = new Intent(ViewTransactionActivity.this, AddTransactionActivity.class);
                intent.putExtra("id", selected.getId());
                intent.putExtra("amount", selected.getAmount());
                intent.putExtra("category", selected.getCategory());
                intent.putExtra("date", selected.getDate());
                intent.putExtra("type", selected.getType());
                startActivity(intent);
            }
        });

        buttonExit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {finish();}
        });
    }
}
