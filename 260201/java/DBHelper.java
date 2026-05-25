package com.example.on_thi_260201;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class DBHelper extends SQLiteOpenHelper {

    private static int id_don = 32;
    private static final String DATABASE_NAME = "DonHangDB.db";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_DON_HANG = "DonHang";
    public static final String COL_ID = "ID";
    public static final String COL_NAME = "TenHang";
    public static final String COL_PRICE = "GiaHang";
    public static final String COL_DATE = "NgayDat";
    public static final String COL_TYPE = "LoaiGiaoHang";

    public DBHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String sql = "create table " + TABLE_DON_HANG + "("
                + COL_ID + " text primary key,"
                + COL_NAME + " text,"
                + COL_PRICE + " real,"
                + COL_DATE + " text,"
                + COL_TYPE + " integer)";
        db.execSQL(sql);
        insertSampleData(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("drop table if exists " + TABLE_DON_HANG);
        onCreate(db);
    }

    private void insertSampleData(SQLiteDatabase db) {
        ContentValues v1 = new ContentValues();
        v1.put(COL_ID, "DH17");
        v1.put(COL_NAME, "Nuoc giat");
        v1.put(COL_PRICE, 1000000);
        v1.put(COL_DATE, "15/01/2023");
        v1.put(COL_TYPE, false);
        db.insert(TABLE_DON_HANG, null, v1);

        ContentValues v2 = new ContentValues();
        v2.put(COL_ID, "DH22");
        v2.put(COL_NAME, "Quat");
        v2.put(COL_PRICE, 1500000);
        v2.put(COL_DATE, "18/01/2023");
        v2.put(COL_TYPE, true);
        db.insert(TABLE_DON_HANG, null, v2);

        ContentValues v3 = new ContentValues();
        v3.put(COL_ID, "DH27");
        v3.put(COL_NAME, "Ao thun");
        v3.put(COL_PRICE, 800000);
        v3.put(COL_DATE, "22/01/2023");
        v3.put(COL_TYPE, true);
        db.insert(TABLE_DON_HANG, null, v3);

        ContentValues v4 = new ContentValues();
        v4.put(COL_ID, "DH32");
        v4.put(COL_NAME, "Binh hoa");
        v4.put(COL_PRICE, 300000);
        v4.put(COL_DATE, "17/01/2023");
        v4.put(COL_TYPE, false);
        db.insert(TABLE_DON_HANG, null, v4);
    }

    public ArrayList<DonHang> getAllDonHang() {
        ArrayList<DonHang> DonHangList = new ArrayList<>();

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "select * from " + TABLE_DON_HANG,
                null
        );
        if(cursor.moveToFirst()) {
            do {
                DonHang s = new DonHang(
                        cursor.getString(0),
                        cursor.getString(1),
                        cursor.getFloat(2),
                        cursor.getString(3),
                        cursor.getInt(4) == 1
                );
                DonHangList.add(s);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return DonHangList;
    }

    public void insertDonHang(DonHang d) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(COL_ID, d.getID());
        values.put(COL_NAME, d.getTenHang());
        values.put(COL_DATE, d.getNgayDat());
        values.put(COL_PRICE, d.getGiaHang());
        values.put(COL_TYPE, d.isLoaiGiaoHang());

        db.insert(TABLE_DON_HANG, null, values);
        db.close();
    }

    public void updateDonHang(DonHang s) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(COL_NAME, s.getTenHang());
        values.put(COL_PRICE, s.getGiaHang());
        values.put(COL_DATE, s.getNgayDat());
        values.put(COL_TYPE, s.isLoaiGiaoHang());

        db.update(
                TABLE_DON_HANG,
                values,
                COL_ID + "=?",
                new String[]{s.getID()}
        );
        db.close();
    }

    public void deleteDonHang(String DonHangID) {
        SQLiteDatabase db = this.getWritableDatabase();

        db.delete(
                TABLE_DON_HANG,
                COL_ID + "=?",
                new String[]{DonHangID}
        );
        db.close();
    }

    public float getAverageThanhTien() {
        ArrayList<DonHang> DonHangList = getAllDonHang();

        if(DonHangList.isEmpty())
            return 0;

        float tong = 0;
        for(DonHang s : DonHangList) {
            tong += s.tinhThanhTien();
        }
        return tong / DonHangList.size();
    }

    public String generateNextID() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT " + COL_ID +
                        " FROM " + TABLE_DON_HANG +
                        " ORDER BY " + COL_ID + " DESC LIMIT 1",
                null
        );

        int next = 17;
        if(cursor.moveToFirst()) {
            String lastID = cursor.getString(0);
            next = Integer.parseInt(
                    lastID.replace("DH", "")
            ) + 5;
        }

        cursor.close();
        db.close();

        return "DH" + next;
    }

}
