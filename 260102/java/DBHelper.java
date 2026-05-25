package com.example.onthi_25_05;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class DBHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "BookDB.db";
    private static final int DATABASE_VERSION = 2;

    private static final String TABLE_BOOK = "Book";
    public static final String COL_ID = "ID";
    public static final String COL_NAME = "Name";
    public static final String COL_AUTHOR = "Author";
    public static final String COL_PRICE = "Price";
    public static final String COL_QUANTITY = "Quantity";
    public static final String COL_TYPE = "Type";

    public DBHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String sql = "create table " + TABLE_BOOK + "("
                + COL_ID + " text primary key,"
                + COL_NAME + " text,"
                + COL_AUTHOR + " text,"
                + COL_PRICE + " real,"
                + COL_QUANTITY + " integer,"
                + COL_TYPE + " integer)";
        db.execSQL(sql);
        insertSampleData(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("drop table if exists " + TABLE_BOOK);
        onCreate(db);
    }

    private void insertSampleData(SQLiteDatabase db) {
        ContentValues v1 = new ContentValues();
        v1.put(COL_ID, "BK35");
        v1.put(COL_NAME, "Dac Nhan Tam");
        v1.put(COL_AUTHOR, "Dale Carnegie");
        v1.put(COL_PRICE, 50000);
        v1.put(COL_QUANTITY, 10);
        v1.put(COL_TYPE, 0);
        db.insert(TABLE_BOOK, null, v1);

        ContentValues v2 = new ContentValues();
        v2.put(COL_ID, "BK52");
        v2.put(COL_NAME, "Bo Gia");
        v2.put(COL_AUTHOR, "Mario Puzo");
        v2.put(COL_PRICE, 100000);
        v2.put(COL_QUANTITY, 15);
        v2.put(COL_TYPE, 1);
        db.insert(TABLE_BOOK, null, v2);

        ContentValues v3 = new ContentValues();
        v3.put(COL_ID, "BK69");
        v3.put(COL_NAME, "Luoc Su Loai Nguoi");
        v3.put(COL_AUTHOR, "Yuval Noah Harari");
        v3.put(COL_PRICE, 150000);
        v3.put(COL_QUANTITY, 10);
        v3.put(COL_TYPE, 2);
        db.insert(TABLE_BOOK, null, v3);

        ContentValues v4 = new ContentValues();
        v4.put(COL_ID, "BK86");
        v4.put(COL_NAME, "So Do");
        v4.put(COL_AUTHOR, "Vu Trong Phung");
        v4.put(COL_PRICE, 50000);
        v4.put(COL_QUANTITY, 10);
        v4.put(COL_TYPE, 2);
        db.insert(TABLE_BOOK, null, v4);
    }

    public void insertBook(Book s) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(COL_ID, s.getID());
        values.put(COL_NAME, s.getName());
        values.put(COL_AUTHOR, s.getAuthor());
        values.put(COL_PRICE, s.getPrice());
        values.put(COL_QUANTITY, s.getQuantity());
        values.put(COL_TYPE, s.getType());

        db.insert(TABLE_BOOK, null, values);
        db.close();
    }

    public ArrayList<Book> getAllBook() {
        ArrayList<Book> bookList = new ArrayList<>();

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "select * from " + TABLE_BOOK,
                null
        );
        if(cursor.moveToFirst()) {
            do {
                Book s = new Book(
                        cursor.getString(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getFloat(3),
                        cursor.getInt(4),
                        cursor.getInt(5)
                );
                bookList.add(s);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return bookList;
    }

    public void updateBook(Book s) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(COL_NAME, s.getName());
        values.put(COL_AUTHOR, s.getAuthor());
        values.put(COL_PRICE, s.getPrice());
        values.put(COL_QUANTITY, s.getQuantity());
        values.put(COL_TYPE, s.getType());

        db.update(
                TABLE_BOOK,
                values,
                COL_ID + "=?",
                new String[]{s.getID()}
        );
        db.close();
    }

    public void deleteBook(String bookID) {
        SQLiteDatabase db = this.getWritableDatabase();

        db.delete(
                TABLE_BOOK,
                COL_ID + "=?",
                new String[]{bookID}
        );
        db.close();
    }

    private String getOrderByCol(String col) {
        switch (col) {
            case COL_NAME:
            case COL_AUTHOR:
            case COL_PRICE:
                return col;

            default:
                return COL_PRICE;
        }
    }
    public ArrayList<Book> getAllBookSortedBy(String col, boolean sortedDesc) {
        ArrayList<Book> bookList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        String orderBy = getOrderByCol(col);
        String sorted = sortedDesc? "desc" : "asc";

        String sql = "select * from " + TABLE_BOOK + " "
                + "order by " + orderBy + " "
                + sorted;

        Cursor cursor = db.rawQuery(sql, null);
        if(cursor.moveToFirst()) {
            do {
                Book s = new Book(
                        cursor.getString(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getFloat(3),
                        cursor.getInt(4),
                        cursor.getInt(5)
                );
                bookList.add(s);
            } while(cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return bookList;
    }

    public float getAverageThanhTien() {
        ArrayList<Book> bookList = getAllBook();

        if(bookList.isEmpty())
            return 0;

        float tong = 0;
        for(Book s : bookList) {
            tong += s.tinhThanhTien();
        }
        return tong / bookList.size();
    }

}
