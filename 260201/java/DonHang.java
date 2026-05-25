package com.example.on_thi_260201;

import java.io.Serializable;
import java.util.Date;

public class DonHang implements Serializable {
    private final int A = 35;
    private final int B = 17;
    private final int C = 5;

    private final String ID;
    private String TenHang;
    private float GiaHang;
    private String NgayDat;
    private boolean LoaiGiaoHang;

    public DonHang(String id, String tenHang, float giaHang, String ngayDat, boolean loaiGiaoHang) {
        ID = id;
        TenHang = tenHang;
        NgayDat = ngayDat;
        GiaHang = giaHang;
        LoaiGiaoHang = loaiGiaoHang;
    }

    public String getID() { return ID; }
    public String getTenHang() { return TenHang; }
    public boolean isLoaiGiaoHang() { return LoaiGiaoHang; }
    public float getGiaHang() { return GiaHang; }
    public String getNgayDat() { return NgayDat; }

    public void setTenHang(String tenHang) { TenHang = tenHang; }
    public void setNgayDat(String ngayDat) { NgayDat = ngayDat; }
    public void setGiaHang(float giaHang) { GiaHang = giaHang; }
    public void setLoaiGiaoHang(boolean loaiGiaoHang) { LoaiGiaoHang = loaiGiaoHang; }

    public float tinhThanhTien() {
        float thanhTien = isLoaiGiaoHang() ? 50000 : 0;

        if(GiaHang < 1000000) {
            thanhTien += (A + 1) * 2000;
        } else {
            thanhTien += (A + 1) * 3000;
        }
        thanhTien += getGiaHang();

        return thanhTien;
    }
}
