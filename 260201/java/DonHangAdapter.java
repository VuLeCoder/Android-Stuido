package com.example.on_thi_260201;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class DonHangAdapter extends BaseAdapter {
    private final static int[] colorList = {Color.YELLOW, Color.WHITE, Color.RED};
    private static int index = 0;
    Activity activity;
    ArrayList<DonHang> donHangList;
    LayoutInflater inflater;

    public DonHangAdapter(Activity activity, ArrayList<DonHang> donHangList) {
        this.activity = activity;
        this.donHangList = donHangList;
        inflater = activity.getLayoutInflater();
    }

    @Override
    public int getCount() {
        return donHangList.size();
    }

    @Override
    public Object getItem(int position) {
        return donHangList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @SuppressLint({"ViewHolder", "InflateParams"})
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        convertView = inflater.inflate(
                R.layout.item_view,
                null
        );

        TextView tvTenHang = convertView.findViewById(R.id.tv_item_TenHang);
        TextView tvLoaiGiaoHang = convertView.findViewById(R.id.tv_item_LoaiGiaoHang);
        TextView tvNgayDat = convertView.findViewById(R.id.tv_item_NgayDat);
        TextView tvGiaHang = convertView.findViewById(R.id.tv_item_GiaHang);
        TextView tvThanhTien = convertView.findViewById(R.id.tv_item_ThanhTien);

        DonHang donHang = donHangList.get(position);
        tvTenHang.setText(donHang.getTenHang());
        tvLoaiGiaoHang.setText(donHang.isLoaiGiaoHang() ? "Nhanh" : "Thuong");
        tvGiaHang.setText(String.valueOf(donHang.getGiaHang()));
        tvNgayDat.setText(donHang.getNgayDat());
        tvThanhTien.setText(String.valueOf(donHang.tinhThanhTien()));

        convertView.setBackgroundColor(colorList[index]);
        index = (index + 1) % colorList.length;
        return convertView;
    }
}
