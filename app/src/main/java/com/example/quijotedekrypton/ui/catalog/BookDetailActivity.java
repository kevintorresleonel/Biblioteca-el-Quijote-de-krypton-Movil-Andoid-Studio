package com.example.quijotedekrypton.ui.catalog;


import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.example.quijotedekrypton.R;
import com.example.quijotedekrypton.models.Book;

public class BookDetailActivity extends AppCompatActivity {

    ImageView imgCover;
    TextView tvTitleDetail, tvAuthorDetail, tvDescription;
    Button btnRequestLoan;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_detail);

        imgCover = findViewById(R.id.imgCoverDetail);
        tvTitleDetail = findViewById(R.id.tvTitleDetail);
        tvAuthorDetail = findViewById(R.id.tvAuthorDetail);
        tvDescription = findViewById(R.id.tvDescription);
        btnRequestLoan = findViewById(R.id.btnRequestLoan);

        Book book = (Book) getIntent().getSerializableExtra("book");
        if (book != null) {
            tvTitleDetail.setText(book.title);
            tvAuthorDetail.setText(book.author + " • " + book.year);
            tvDescription.setText(book.description);

            if (book.coverUrl != null) {
                Glide.with(this).load(book.coverUrl).into(imgCover);
            } else {
                imgCover.setImageResource(R.drawable.ic_book_placeholder);
            }

            btnRequestLoan.setOnClickListener(v -> {
                // abrir actividad de solicitud de préstamo
            });
        }
    }
}