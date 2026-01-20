package com.example.groceryapp_project.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.content.Intent;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.groceryapp_project.R;
import com.example.groceryapp_project.models.PopularModel;

import java.util.List;

public class PopularAdapter extends RecyclerView.Adapter<PopularAdapter.ViewHolder> {

    Context context;
    List<PopularModel> popularList;

    public PopularAdapter(Context context, List<PopularModel> popularList) {
        this.context = context;
        this.popularList = popularList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.popular_item, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        String imgUrl = popularList.get(position).getImg_url();
        
        if (imgUrl != null && (imgUrl.startsWith("http") || imgUrl.startsWith("android.resource"))) {
            Glide.with(context).load(imgUrl).into(holder.popImg);
        } else {
            int resId = context.getResources().getIdentifier(imgUrl, "drawable", context.getPackageName());
            if (resId != 0) {
                Glide.with(context).load(resId).into(holder.popImg);
            }
        }
        
        holder.popName.setText(popularList.get(position).getName());
        holder.popDes.setText(popularList.get(position).getDescription());
        holder.popRating.setText(popularList.get(position).getRating());
        holder.popDiscount.setText(popularList.get(position).getDiscount());

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, com.example.groceryapp_project.DetailedActivity.class);
                intent.putExtra("detailed", popularList.get(position));
                context.startActivity(intent);
            }
        });

    }

    @Override
    public int getItemCount() {
        return popularList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        ImageView popImg;
        TextView popName, popDes, popRating, popDiscount;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            popImg = itemView.findViewById(R.id.pop_img);
            popName = itemView.findViewById(R.id.pop_name);
            popDes = itemView.findViewById(R.id.pop_des);
            popRating = itemView.findViewById(R.id.pop_rating);
            popDiscount = itemView.findViewById(R.id.pop_discount); // Ensure this ID exists in popular_item.xml
        }
    }
}
