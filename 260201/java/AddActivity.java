package com.example.on_thi_260201;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.widget.ToggleButton;

import androidx.appcompat.app.AppCompatActivity;


public class AddActivity extends AppCompatActivity {

    EditText edtID, edtNgay, edtTenHang, edtGiaHang;
    ToggleButton tbLoai;
    Button btnThem, btnQuayVe;

    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add);

        initView();

        dbHelper = new DBHelper(this);

        edtID.setText(dbHelper.generateNextID());
        edtID.setEnabled(false);

        edtTenHang.setText("");
        edtNgay.setText("26/05/2026");
        edtGiaHang.setText("0.0");

        btnThem.setOnClickListener(v -> {
            String id = edtID.getText().toString();
            String ngay = edtNgay.getText().toString();
            String tenHang = edtTenHang.getText().toString();

            float giaHang = Float.parseFloat(
                    edtGiaHang.getText().toString()
            );

            boolean loai = tbLoai.isChecked();

            DonHang d = new DonHang(
                    id,
                    tenHang,
                    giaHang,
                    ngay,
                    loai
            );

            dbHelper.insertDonHang(d);

            Toast.makeText(this,
                    "Thêm thành công",
                    Toast.LENGTH_SHORT).show();

            finish();
        });

        btnQuayVe.setOnClickListener(v -> {
            finish();
        });
    }

    private void initView() {
        edtID = findViewById(R.id.edt_add_ID);
        edtNgay = findViewById(R.id.edt_add_NgayThang);
        edtTenHang = findViewById(R.id.edt_add_TenHang);
        edtGiaHang = findViewById(R.id.edt_add_GiaHang);

        tbLoai = findViewById(R.id.tbBtn_add_LoaiGiaoHang);

        btnThem = findViewById(R.id.btn_add_add);
        btnQuayVe = findViewById(R.id.btn_add_return);
    }
}
