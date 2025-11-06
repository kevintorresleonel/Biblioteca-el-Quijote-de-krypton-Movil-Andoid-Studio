package com.example.quijotedekrypton.ui.catalog;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.quijotedekrypton.R;
import com.example.quijotedekrypton.adapters.BookAdapter;
import com.example.quijotedekrypton.models.Book;
import com.example.quijotedekrypton.repository.MockRepository;

import java.util.List;

public class CatalogActivity extends AppCompatActivity {
    RecyclerView rvBooks;
    List<Book> books;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_catalog);

        rvBooks = findViewById(R.id.rvBooks);
        rvBooks.setLayoutManager(new LinearLayoutManager(this));

        books = MockRepository.getBooks();
        BookAdapter adapter = new BookAdapter(this, books, book -> {
            Intent intent = new Intent(CatalogActivity.this, BookDetailActivity.class);
            intent.putExtra("book", book);
            startActivity(intent);
        });

        rvBooks.setAdapter(adapter);
    }
}
