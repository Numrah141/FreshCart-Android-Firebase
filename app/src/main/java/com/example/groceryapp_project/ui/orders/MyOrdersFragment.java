package com.example.groceryapp_project.ui.orders;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.groceryapp_project.R;
import com.example.groceryapp_project.adapters.MyOrdersAdapter;
import com.example.groceryapp_project.models.MyOrdersModel;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class MyOrdersFragment extends Fragment {

    RecyclerView recyclerView;
    MyOrdersAdapter adapter;
    List<MyOrdersModel> list;

    FirebaseDatabase database;
    FirebaseAuth auth;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_my_orders, container, false);

        database = FirebaseDatabase.getInstance();
        auth = FirebaseAuth.getInstance();

        recyclerView = root.findViewById(R.id.orders_rec);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        list = new ArrayList<>();
        adapter = new MyOrdersAdapter(getContext(), list);
        recyclerView.setAdapter(adapter);

        loadOrdersFromFirebase();

        return root;
    }

    private void loadOrdersFromFirebase() {
        if (auth.getCurrentUser() == null) return;

        database.getReference().child("Orders").child(auth.getUid())
                .addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        list.clear();
                        for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                             MyOrdersModel model = dataSnapshot.getValue(MyOrdersModel.class);
                             if (model != null) {
                                 // Handle potential type mismatch (totalAmount can be int in Firebase but model expects String?)
                                 // Let's check MyOrdersModel
                                 list.add(model);
                             }
                        }
                        adapter.notifyDataSetChanged();
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        Toast.makeText(getContext(), "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
    }
}
