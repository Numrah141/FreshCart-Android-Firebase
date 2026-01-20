package com.example.groceryapp_project.ui;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import com.example.groceryapp_project.R;
import com.example.groceryapp_project.adapters.MyCartAdapter;
import com.example.groceryapp_project.models.MyCartModel;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class MyCartFragment extends Fragment {

    FirebaseDatabase database;
    FirebaseAuth auth;
    RecyclerView recyclerView;
    MyCartAdapter cartAdapter;
    List<MyCartModel> cartModelList;
    TextView overTotalAmount;
    int totalAmount = 0;
    android.widget.Button buyNow;

    public MyCartFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View root = inflater.inflate(R.layout.fragment_my_cart, container, false);

        database = FirebaseDatabase.getInstance();
        auth = FirebaseAuth.getInstance();

        recyclerView = root.findViewById(R.id.recyclerview);
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        overTotalAmount = root.findViewById(R.id.over_total_amount);
        buyNow = root.findViewById(R.id.buy_now);

        cartModelList = new ArrayList<>();
        cartAdapter = new MyCartAdapter(getActivity(), cartModelList);
        recyclerView.setAdapter(cartAdapter);

        buyNow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (totalAmount > 0) {
                   placeOrder();
                } else {
                    Toast.makeText(getContext(), "Cart is Empty", Toast.LENGTH_SHORT).show();
                }
            }
        });

        loadCartFromFirebase();

        return root;
    }

    private void loadCartFromFirebase() {
        if (auth.getCurrentUser() == null) return;

        database.getReference().child("AddToCart").child(auth.getCurrentUser().getUid())
                .addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        cartModelList.clear();
                        totalAmount = 0;
                        for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                            MyCartModel model = dataSnapshot.getValue(MyCartModel.class);
                            if (model != null) {
                                model.setDocumentId(dataSnapshot.getKey()); // Store Firebase key for deletion
                                totalAmount += model.getTotalPrice();
                                cartModelList.add(model);
                            }
                        }
                        cartAdapter.notifyDataSetChanged();
                        overTotalAmount.setText("Total Amount : $" + totalAmount);
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        Toast.makeText(getActivity(), "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
    }

    private void placeOrder() {
        if (auth.getCurrentUser() == null) return;
        
        String uid = auth.getCurrentUser().getUid();
        String saveCurrentTime, saveCurrentDate;
        java.util.Calendar calForDate = java.util.Calendar.getInstance();
        java.text.SimpleDateFormat currentDate = new java.text.SimpleDateFormat("MM MMM, yyyy");
        saveCurrentDate = currentDate.format(calForDate.getTime());
        java.text.SimpleDateFormat currentTime = new java.text.SimpleDateFormat("HH:mm:ss a");
        saveCurrentTime = currentTime.format(calForDate.getTime());

        // Create Order Map
        java.util.HashMap<String, Object> orderMap = new java.util.HashMap<>();
        orderMap.put("totalAmount", totalAmount);
        orderMap.put("currentDate", saveCurrentDate);
        orderMap.put("currentTime", saveCurrentTime);
        orderMap.put("status", "Placed");
        
        // Save to Firebase
        database.getReference().child("Orders").child(uid).push().setValue(orderMap)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                         // Clear Firebase Cart
                        database.getReference().child("AddToCart").child(uid).removeValue();
                        Toast.makeText(getContext(), "Order Placed Successfully", Toast.LENGTH_SHORT).show();
                        
                        // Navigate to Orders
                        androidx.navigation.Navigation.findNavController(getView()).navigate(R.id.nav_orders);
                    }
                });
    }
}
