package com.example.on_thi_260201;

import android.content.Intent;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class MainActivity extends AppCompatActivity {

    ListView lvDonHangList;
    Button btnSort;
    TextView tvTrungBinh;

    FloatingActionButton fabAdd;
    DBHelper dbHelper;
    ArrayList<DonHang> donHangList;
    DonHangAdapter adapter;

    boolean sotedDesc = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initView();
        dbHelper = new DBHelper(this);
        loadData();

        fabAdd.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddActivity.class);
            startActivity(intent);
        });

        btnSort.setOnClickListener(v -> {
            Collections.sort(donHangList, (a, b) -> {
                float t1 = a.tinhThanhTien();
                float t2 = b.tinhThanhTien();

                return sotedDesc
                        ? Float.compare(t2, t1)
                        : Float.compare(t1, t2);
            });

            sotedDesc = !sotedDesc;

            adapter.notifyDataSetChanged();
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        if(dbHelper == null || donHangList == null) return;

        donHangList.clear();
        donHangList.addAll(dbHelper.getAllDonHang());
        adapter.notifyDataSetChanged();

        float avg = dbHelper.getAverageThanhTien();
        tvTrungBinh.setText(String.valueOf(avg));
    }

    private void initView() {
        lvDonHangList = findViewById(R.id.lv_List);
        btnSort = findViewById(R.id.btn_sort);
        tvTrungBinh = findViewById(R.id.tv_ThanhTien);
        fabAdd = findViewById(R.id.fab_main_add);
    }

    private void loadData() {
        if(donHangList == null) {
            donHangList = new ArrayList<>();
        }

        donHangList.clear();
        donHangList.addAll(dbHelper.getAllDonHang());

        if(adapter == null) {
            adapter = new DonHangAdapter(this, donHangList);
            lvDonHangList.setAdapter(adapter);
        } else {
            adapter.notifyDataSetChanged();
        }

        float avg = dbHelper.getAverageThanhTien();
        tvTrungBinh.setText(String.valueOf(avg));
    }

}
