package com.example.onthi_25_05;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class BookAdapter extends BaseAdapter {

    Activity activity;
    ArrayList<Book> bookList;
    LayoutInflater inflater;

    public BookAdapter(Activity activity, ArrayList<Book> bookList) {
        this.activity = activity;
        this.bookList = bookList;
        inflater = activity.getLayoutInflater();
    }

    @Override
    public int getCount() {
        return bookList.size();
    }

    @Override
    public Object getItem(int position) {
        return bookList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @SuppressLint({"ViewHolder", "InflateParams"})
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        convertView = inflater.inflate(
                R.layout.book_item,
                null
        );

        TextView tvName = convertView.findViewById(R.id.tv_name);
        TextView tvAuthor = convertView.findViewById(R.id.tv_author);
        TextView tvPrice = convertView.findViewById(R.id.tv_Price);
        TextView tvQuantity = convertView.findViewById(R.id.tv_Quantity);
        TextView tvThanhTien = convertView.findViewById(R.id.tv_ThanhTien);

        Book s = bookList.get(position);
        tvName.setText(s.getName());
        tvAuthor.setText(s.getAuthor());
        tvPrice.setText(String.valueOf(s.getPrice()));
        tvQuantity.setText(String.valueOf(s.getQuantity()));
        tvThanhTien.setText(String.valueOf(s.getThanhTien()));

        if(s.getThanhTien() > 1000000) {
            convertView.setBackgroundColor(Color.YELLOW);
        }

        return convertView;
    }
}
