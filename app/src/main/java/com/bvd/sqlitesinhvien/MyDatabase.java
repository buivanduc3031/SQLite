package com.bvd.sqlitesinhvien;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

public class MyDatabase {
    SQLiteDatabase database;
    DBHelper helper;

    public MyDatabase(Context context) {
        helper = new DBHelper(context);
        database = helper.getWritableDatabase();
    }

    public Cursor getAllSinhVien() {
        String[] col = {
                DBHelper.COLUMN_ID,
                DBHelper.COLUMN_NAME,
                DBHelper.COlUMN_CLASS
        };
        // Added a space before DESC
        return database.query(DBHelper.TABLE_NAME, col, null, null,
                null, null, DBHelper.COLUMN_ID + " DESC");
    }

    public long addSinhVien(SinhVien sinhvien) {
        ContentValues values = new ContentValues();
        values.put(DBHelper.COLUMN_NAME, sinhvien.get_name());
        values.put(DBHelper.COlUMN_CLASS, sinhvien.get_class());

        return database.insert(DBHelper.TABLE_NAME, null, values);
    }

    public long deleteSinhVien(SinhVien sinhvien) {
        return database.delete(DBHelper.TABLE_NAME,
                DBHelper.COLUMN_ID + "=?", new String[]{String.valueOf(sinhvien.get_id())});
    }

    public long updateSinhVien(SinhVien sinhvien) {
        ContentValues values = new ContentValues();
        values.put(DBHelper.COLUMN_NAME, sinhvien.get_name());
        values.put(DBHelper.COlUMN_CLASS, sinhvien.get_class()); // Fixed: was using COLUMN_NAME again

        return database.update(DBHelper.TABLE_NAME, values,
                DBHelper.COLUMN_ID + "=?", new String[]{String.valueOf(sinhvien.get_id())});
    }
}
