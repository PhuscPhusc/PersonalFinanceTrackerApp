package com.example.personalfinancetrackerapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class DBHelper extends SQLiteOpenHelper {
    public DBHelper(@Nullable Context context) {
        super(context, "PersonalFinance.DB", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        // Tạo bảng transactions
        sqLiteDatabase.execSQL("CREATE TABLE Transactions(" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "amount TEXT," +
                "category TEXT," +
                "date TEXT," +
                "type TEXT"+ // "Income" hoặc "Expense"
                ")");
    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS Transactions");
        onCreate(sqLiteDatabase);

    }

    public ArrayList<Transaction> getAllTransaction () {
        ArrayList<Transaction> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM Transactions ORDER BY date DESC", null); //"SELECT * FROM transactions

        if (cursor != null && cursor.moveToFirst()) {
            while (!cursor.isAfterLast()) {
                list.add(new Transaction(
                        cursor.getInt(0),       //id
                        cursor.getString(1),    //amount
                        cursor.getString(2),    //category
                        cursor.getString(3),    //date
                        cursor.getString(4)    //type
                ));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return list;
    }

    public int insertTransaction(Transaction transaction) {
        SQLiteDatabase db = this.getWritableDatabase();
        android.content.ContentValues content = new android.content.ContentValues();
        content.put("amount", transaction.getAmount());
        content.put("category", transaction.getCategory());
        content.put("date", transaction.getDate());
        content.put("type", transaction.getType());

        int result = (int) db.insert("Transactions", null, content);
        db.close();
        return result;
    }

    public int deleteTransaction(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int result = db.delete("Transactions", "id = ?", new String[]{String.valueOf(id)});
        db.close();
        return result;
    }

    public int updateTransaction(Transaction transaction) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues content = new ContentValues();
        content.put("amount", transaction.getAmount());
        content.put("category", transaction.getCategory());
        content.put("date", transaction.getDate());
        content.put("type", transaction.getType());

        int result = db.update("Transactions", content, "id = ?", new String[]{String.valueOf(transaction.getId())});
        db.close();
        return result;
    }


}
