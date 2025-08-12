package com.example.personalfinancetrackerapp;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Calendar;

public class AddTransactionActivity extends AppCompatActivity {
    EditText editTextAmount, editTextCategory, editTextDate;
    RadioGroup radioGroupType;
    RadioButton radioButtonIncome, radioButtonExpense;
    Button buttonSave, buttonExit;
    DBHelper dbHelper;

    boolean isEditMode = false;//isEditMode: đánh dấu có đang ở chế độ chỉnh sửa không.
    int editId = -1;//editId: ID của giao dịch cần chỉnh sửa.


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_transaction);

        //Ánh xạ các view
        editTextAmount = findViewById(R.id.editTextAmount);
        editTextCategory = findViewById(R.id.editTextCategory);
        editTextDate = findViewById(R.id.editTextDate);
        radioGroupType = findViewById(R.id.radioGroupType);
        radioButtonIncome = findViewById(R.id.radioButtonIncome);
        radioButtonExpense = findViewById(R.id.radioButtonExpense);
        buttonSave = findViewById(R.id.buttonSave);
        buttonExit = findViewById(R.id.buttonExit);

        dbHelper = new DBHelper(this);//Khởi tạo DBHelper

        // Kiểm tra xem có dữ liệu sửa được gửi từ ViewTransactionActivity không
        Intent intent = getIntent();
        if (intent.hasExtra("id")) {

            isEditMode = true;
        //Nếu Intent chứa id, thì đây là chế độ sửa (chuyển từ ViewTransactionActivity sang để sửa một giao dịch)
            // Đây là chế độ "Edit", Lấy dữ liệu của giao dịch được truyền qua từ màn hình trước
            editId = intent.getIntExtra("id", -1);//Lấy ID của giao dịch cần sửa.
            String amount = intent.getStringExtra("amount");
            String category = intent.getStringExtra("category");
            String date = intent.getStringExtra("date");
            String type = intent.getStringExtra("type");

            // Hiển thị dữ liệu lên các ô, Đưa dữ liệu vào các EditText để người dùng có thể chỉnh sửa.
            editTextAmount.setText(amount);
            editTextCategory.setText(category);
            editTextDate.setText(date);
            if (type.equals("Income")) { //Chọn đúng RadioButton tương ứng với loại giao dịch: Income hoặc Expense
                radioButtonIncome.setChecked(true);
            } else {
                radioButtonExpense.setChecked(true);
            }
        }
        // Chọn ngày bằng DatePicker
        editTextDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                final Calendar c = Calendar.getInstance();
                int year = c.get(Calendar.YEAR);
                int month = c.get(Calendar.MONTH);
                int day = c.get(Calendar.DAY_OF_MONTH);
                //Lấy ngày hiện tại để hiển thị làm mặc định trong lịch.

                DatePickerDialog datePickerDialog = new DatePickerDialog(AddTransactionActivity.this, (view1, year1, month1, dayOfMonth) -> {
                    String selecedDate = year1 + "-"+ String.format("%02d", month1 + 1) + "-" + String.format("%02d", dayOfMonth);
                    editTextDate.setText(selecedDate);
                }, year, month, day);
                datePickerDialog.show();
                //Tạo dialog chọn ngày.
                //Khi chọn xong → hiển thị kết quả dưới định dạng "yyyy-MM-dd" (ví dụ: 2025-06-27) vào editTextDate
            }
        });

        // Lưu giao dịch
        buttonSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String amount = editTextAmount.getText().toString();
                String category = editTextCategory.getText().toString();
                String date = editTextDate.getText().toString();
                String type = radioButtonIncome.isChecked() ? "Income" : "Expense";//Kiểm tra Radio nào được chọn để xác định "Income" hay "Expense".
                //Lấy nội dung người dùng nhập vào

                if (amount.isEmpty() || category.isEmpty() || date.isEmpty()) {
                    Toast.makeText(AddTransactionActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                    return;
                    //Nếu còn trống bất kỳ trường nào thì thông báo và không lưu.
                }

                if (isEditMode) {
                    // Chế độ sửa
                    Transaction updated = new Transaction(editId, amount, category, date, type);
                    int result = dbHelper.updateTransaction(updated);
                    //Tạo đối tượng Transaction mới với id cũ, Gọi hàm updateTransaction() từ DBHelper để cập nhật dữ liệu vào SQLite DB.
                    if (result > 0) {
                        Toast.makeText(AddTransactionActivity.this, "Transaction updated", Toast.LENGTH_SHORT).show();
                        finish();
                    } else {
                        Toast.makeText(AddTransactionActivity.this, "Update failed", Toast.LENGTH_SHORT).show();
                    }
                    //Nếu kết quả cập nhật > 0 (thành công) → thông báo và quay lại màn trước, Nếu không thì báo lỗi
                }else {
                    // Chế độ thêm mới
                    Transaction transaction = new Transaction(amount, category, date, type);
                    int result = dbHelper.insertTransaction(transaction);//Gọi insertTransaction() để lưu vào DB.
                    if (result != -1) {
                        Toast.makeText(AddTransactionActivity.this, "Transaction saved", Toast.LENGTH_SHORT).show();
                        finish();
                    } else {
                        Toast.makeText(AddTransactionActivity.this, "Save failed", Toast.LENGTH_SHORT).show();
                    }
                }
            }


        });
        buttonExit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {finish();}
        });



    }
}