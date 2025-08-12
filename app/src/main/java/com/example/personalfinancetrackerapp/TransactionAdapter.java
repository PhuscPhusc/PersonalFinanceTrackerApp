package com.example.personalfinancetrackerapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.RadioButton;
import android.widget.TextView;

import java.util.ArrayList;
//TransactionAdapter.java, đây là adapter dùng để hiển thị danh sách các giao dịch trong một ListView, và cho phép người dùng chọn một giao dịch bằng RadioButton.
public class TransactionAdapter extends BaseAdapter {

    private Context context;
    private ArrayList<Transaction> transactionList;
    private int selectedPosition = -1; // vị trí được chọn, selectedPosition: giữ vị trí hiện tại của giao dịch được chọn (để đánh dấu RadioButton).

    public TransactionAdapter(Context context, ArrayList<Transaction> transactionList) {
        this.context = context;
        this.transactionList = transactionList;
    } //Khởi tạo adapter với context và danh sách giao dịch

    @Override
    public int getCount() {
        return transactionList.size();// Trả về số lượng phần tử.
    }

    @Override
    public Object getItem(int position) {
        return transactionList.get(position);//Trả về Transaction ở vị trí được chỉ định.
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    public Transaction getSelectedTransaction() {
        if (selectedPosition >= 0 && selectedPosition < transactionList.size()) {
            return transactionList.get(selectedPosition);
        }
        return null;
    }//Dùng để lấy Transaction hiện được chọn thông qua RadioButton.

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;

        // Inflate layout nếu cần
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.transaction_item, parent, false);
            holder = new ViewHolder();
            holder.textViewTransaction = convertView.findViewById(R.id.textViewTransaction);
            holder.radioButtonSelect = convertView.findViewById(R.id.radioButtonSelect);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        // Gán nội dung
        Transaction transaction = transactionList.get(position);
        String display = transaction.getDate() + " - " + transaction.getType() + ": $" + transaction.getAmount() + " - " + transaction.getCategory();
        holder.textViewTransaction.setText(display);
        //Tạo chuỗi mô tả ngắn gọn về giao dịch (VD: 12-06-2025 - Income: $1000 - Salary)

        // Quản lý trạng thái RadioButton
        holder.radioButtonSelect.setChecked(position == selectedPosition);

        // Khi người dùng click vào RadioButton
        holder.radioButtonSelect.setOnClickListener(v -> {
            selectedPosition = position;
            notifyDataSetChanged(); // cập nhật lại giao diện
        });

        return convertView;
    }

    static class ViewHolder {
        TextView textViewTransaction;
        RadioButton radioButtonSelect;
    }
}
