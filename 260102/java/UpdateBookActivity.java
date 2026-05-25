package com.example.onthi_25_05;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class UpdateBookActivity extends AppCompatActivity {

    EditText edtID;
    EditText edtName;
    EditText edtAuthor;
    EditText edtPrice;
    EditText edtQuantity;
    EditText edtType;

    Button btnUpdate;
    Button btnReturn;

    DBHelper dbHelper;

    Book book;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(
                R.layout.activity_edit
        );

        initView();

        dbHelper = new DBHelper(this);

        // GET BOOK
        book = (Book) getIntent()
                .getSerializableExtra("bookData");

        // SHOW OLD DATA
        edtID.setText(book.getID());

        edtName.setText(book.getName());

        edtAuthor.setText(book.getAuthor());

        edtPrice.setText(
                String.valueOf(book.getPrice())
        );

        edtQuantity.setText(
                String.valueOf(book.getQuantity())
        );

        // KHONG CHO SUA ID
        edtID.setEnabled(false);

        // UPDATE
        btnUpdate.setOnClickListener(v -> {

            Book b = new Book(
                    edtID.getText().toString(),
                    edtName.getText().toString(),
                    edtAuthor.getText().toString(),

                    Float.parseFloat(
                            edtPrice.getText().toString()
                    ),

                    Integer.parseInt(
                            edtQuantity.getText().toString()
                    ),

                    book.getType()
            );

            dbHelper.updateBook(b);

            finish();
        });

        // RETURN
        btnReturn.setOnClickListener(v -> {
            finish();
        });
    }

    private void initView() {
        edtID = findViewById(R.id.edt_ID);
        edtName = findViewById(R.id.edt_Name);
        edtAuthor = findViewById(R.id.edt_Author);
        edtPrice = findViewById(R.id.edt_Price);
        edtQuantity = findViewById(R.id.edt_Quantity);

        btnUpdate = findViewById(R.id.btn_Edit);
        btnReturn = findViewById(R.id.btn_Return);
    }
}
