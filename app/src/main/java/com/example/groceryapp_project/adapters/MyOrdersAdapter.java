package com.example.groceryapp_project.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.groceryapp_project.R;
import com.example.groceryapp_project.models.MyOrdersModel;

import java.util.List;

public class MyOrdersAdapter extends RecyclerView.Adapter<MyOrdersAdapter.ViewHolder> {

    Context context;
    List<MyOrdersModel> list;

    public MyOrdersAdapter(Context context, List<MyOrdersModel> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.order_item, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.date.setText("Date: " + list.get(position).getCurrentDate());
        holder.amount.setText("Total Amount: $" + list.get(position).getTotalAmount());
        // Status implementation can be added later if backend supports it.
        // For now hardcoded in XML or we can set it here if Model has it.
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView date, amount, status;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            date = itemView.findViewById(R.id.order_date);
            amount = itemView.findViewById(R.id.order_amount);
            status = itemView.findViewById(R.id.order_status);
        }
    }
}
