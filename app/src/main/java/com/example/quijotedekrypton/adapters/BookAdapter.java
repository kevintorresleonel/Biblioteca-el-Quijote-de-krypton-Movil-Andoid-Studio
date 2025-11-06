package com.example.quijotedekrypton.adapters;


import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.quijotedekrypton.R;
import com.example.quijotedekrypton.models.Book;
import com.bumptech.glide.Glide;

import java.util.List;

public class BookAdapter extends RecyclerView.Adapter<BookAdapter.VH> {

    public interface OnItemClick {
        void onClick(Book book);
    }

    private List<Book> items;
    private OnItemClick listener;
    private Context context;

    public BookAdapter(Context ctx, List<Book> items, OnItemClick listener) {
        this.items = items;
        this.listener = listener;
        this.context = ctx;
    }

    @Override
    public VH onCreateViewHolder(ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_book, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(VH holder, int position) {
        Book b = items.get(position);
        holder.tvTitle.setText(b.title);
        holder.tvAuthor.setText(b.author);
        if (b.coverUrl != null) {
            Glide.with(context).load(b.coverUrl).into(holder.imgCover);
        } else {
            holder.imgCover.setImageResource(R.drawable.ic_book_placeholder); // crea un drawable placeholder
        }
        holder.btnMore.setOnClickListener(v -> listener.onClick(b));
        holder.itemView.setOnClickListener(v -> listener.onClick(b));
    }

    @Override
    public int getItemCount() { return items.size(); }

    static class VH extends RecyclerView.ViewHolder {
        ImageView imgCover;
        TextView tvTitle;
        TextView tvAuthor;
        Button btnMore;

        VH(View v) {
            super(v);
            imgCover = v.findViewById(R.id.imgCover);
            tvTitle = v.findViewById(R.id.tvTitle);
            tvAuthor = v.findViewById(R.id.tvAuthor);
            btnMore = v.findViewById(R.id.btnMore);
        }
    }
}