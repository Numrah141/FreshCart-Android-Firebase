package com.example.groceryapp_project;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.groceryapp_project.adapters.ViewAllAdapter;
import com.example.groceryapp_project.models.PopularModel;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class ViewAllActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    ViewAllAdapter viewAllAdapter;
    List<PopularModel> popularModelList;
    Toolbar toolbar;
    FirebaseDatabase database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_all);

        toolbar = findViewById(R.id.view_all_toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setNavigationOnClickListener(v -> finish());

        String type = getIntent().getStringExtra("type");
        database = FirebaseDatabase.getInstance();
        recyclerView = findViewById(R.id.view_all_rec);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        popularModelList = new ArrayList<>();
        viewAllAdapter = new ViewAllAdapter(this, popularModelList);
        recyclerView.setAdapter(viewAllAdapter);

        // Fetch Data matching Type
        if (type != null && !type.isEmpty()) {
            getSupportActionBar().setTitle(type.substring(0, 1).toUpperCase() + type.substring(1)); // Capitalize
            fetchData(type);
        }
    }

    private void fetchData(String type) {
        // Querying PopularProducts for matched type
        // Note: For a real app, you might have a dedicated "Products" node.
        // We are using PopularProducts as the master list for now.
        DatabaseReference ref = database.getReference().child("PopularProducts");
        
        ref.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                popularModelList.clear();
                for (DataSnapshot doc : snapshot.getChildren()) {
                    PopularModel model = doc.getValue(PopularModel.class);
                    if (model != null && model.getType() != null && model.getType().equalsIgnoreCase(type)) {
                        popularModelList.add(model);
                    }
                }
                viewAllAdapter.notifyDataSetChanged();
                if (popularModelList.isEmpty()) {
                    Toast.makeText(ViewAllActivity.this, "No items found for " + type, Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(ViewAllActivity.this, "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
