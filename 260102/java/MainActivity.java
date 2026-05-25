package com.example.onthi_25_05;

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

public class MainActivity extends AppCompatActivity {

    ListView lvBookList;
    Button btnSort;
    TextView tvTrungBinh;

    FloatingActionButton fabAddSample;
    DBHelper dbHelper;
    ArrayList<Book> bookList;
    BookAdapter adapter;
    boolean sortedDesc = true;
    boolean isAddSampleData = false;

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

        fabAddSample.setOnClickListener(v -> {
            loadData();
        });

        btnSort.setOnClickListener(v -> {
            sortedDesc = !sortedDesc;
            bookList.clear();

            bookList.addAll(
                    dbHelper.getAllBookSortedBy(DBHelper.COL_NAME, sortedDesc)
            );

            adapter.notifyDataSetChanged();
        });

        registerForContextMenu(lvBookList);
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        getMenuInflater().inflate(R.menu.menu_item, menu);
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();

        Book s = bookList.get(info.position);
        if(item.getItemId() == R.id.menu_Edit) {
            Intent intent = new Intent(MainActivity.this, UpdateBookActivity.class);
            intent.putExtra("bookData", s);
            startActivity(intent);
            return true;
        }

        if(item.getItemId() == R.id.menu_Delete) {
            dbHelper.deleteBook(s.getID());
            bookList.remove(info.position);

            adapter.notifyDataSetChanged();
            return true;
        }

        return super.onContextItemSelected(item);
    }

    @Override
    protected void onResume() {
        super.onResume();
        if(dbHelper == null || bookList == null) return;

        bookList.clear();
        bookList.addAll(dbHelper.getAllBook());
        adapter.notifyDataSetChanged();

        float avg = dbHelper.getAverageThanhTien();
        tvTrungBinh.setText(String.valueOf(avg));
    }

    private void initView() {
        lvBookList = findViewById(R.id.lv_bookList);
        btnSort = findViewById(R.id.btn_sort);
        tvTrungBinh = findViewById(R.id.tv_TrungBinh);

        fabAddSample = findViewById(R.id.fab_addSample);
    }

    private void loadData() {
        if(bookList == null) {
            bookList = new ArrayList<>();
        }

        bookList.clear();
        bookList.addAll(dbHelper.getAllBook());

        if(adapter == null) {
            adapter = new BookAdapter(this, bookList);
            lvBookList.setAdapter(adapter);
        } else {
            adapter.notifyDataSetChanged();
        }

        float avg = dbHelper.getAverageThanhTien();
        tvTrungBinh.setText(String.valueOf(avg));
    }
}
