package com.example.loginforms;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ListRecyclerAdapter extends RecyclerView.Adapter<ListRecyclerAdapter.ListRecyclerViewHolder> {

    private ArrayList<String> email;

    private ArrayList<String> password;
    public ListRecyclerAdapter(ArrayList<String> email, ArrayList<String> password){
        this.email = email;
        this.password = password;
    }

    @NonNull
    @Override
    public ListRecyclerAdapter.ListRecyclerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_row, parent, false);

        return new ListRecyclerViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ListRecyclerAdapter.ListRecyclerViewHolder holder, int position) {
        holder.textView.setText(email.get(position));

        holder.textView2.setText(password.get(position));
    }

    @Override
    public int getItemCount() {
        return Math.min(email.size(), password.size());
    }

    public static class ListRecyclerViewHolder extends RecyclerView.ViewHolder {
        protected TextView textView, textView2;

        public ListRecyclerViewHolder(View view){
            super(view);

            textView = view.findViewById(R.id.itemEmail);

            textView2 = view.findViewById(R.id.itemPassword);
        }
    }
}