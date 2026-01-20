package com.example.groceryapp_project;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.bumptech.glide.Glide;
import com.example.groceryapp_project.models.PopularModel;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashMap;

import androidx.annotation.NonNull;

public class DetailedActivity extends AppCompatActivity {

    ImageView detailedImg;
    TextView price, description, quantity, detailedName;
    Button addToCart;
    ImageView addItem, removeItem;
    Toolbar toolbar;

    int totalQuantity = 1;
    long totalPrice = 0; // Changed to long for safety
    PopularModel popularModel = null;
    FirebaseAuth auth;
    private FirebaseDatabase database;
    private boolean isAlreadyInCart = false;
    private String cartItemId = "";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detailed);

        toolbar = findViewById(R.id.detailed_toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        auth = FirebaseAuth.getInstance();
        database = FirebaseDatabase.getInstance();

        final Object object = getIntent().getSerializableExtra("detailed");
        if (object instanceof PopularModel) {
            popularModel = (PopularModel) object;
        }

        detailedImg = findViewById(R.id.detailed_img);
        addItem = findViewById(R.id.add_item);
        removeItem = findViewById(R.id.remove_item);
        price = findViewById(R.id.detailed_price);
        description = findViewById(R.id.detailed_desc);
        description.setSelected(true); // For scrollable if truncated
        quantity = findViewById(R.id.quantity);
        addToCart = findViewById(R.id.add_to_cart);
        detailedName = findViewById(R.id.detailed_name);

        if (popularModel != null) {
            detailedName.setText(popularModel.getName());
            price.setText(popularModel.getDiscount());
            description.setText(popularModel.getDescription());

            // Simple price parsing: Extract numbers from "$2.5 / kg" or "10% OFF"
            try {
                String priceStr = popularModel.getDiscount().replaceAll("[^0-9.]", "");
                if (!priceStr.isEmpty()) {
                    totalPrice = (long) Double.parseDouble(priceStr);
                } else {
                    totalPrice = 5; // Fallback
                }
            } catch (Exception e) {
                totalPrice = 5;
            }

            String imgUrl = popularModel.getImg_url();
            if (imgUrl != null && (imgUrl.startsWith("http") || imgUrl.startsWith("android.resource"))) {
                Glide.with(getApplicationContext()).load(imgUrl).into(detailedImg);
            } else {
                int resId = getResources().getIdentifier(imgUrl, "drawable", getPackageName());
                if (resId != 0) {
                    Glide.with(getApplicationContext()).load(resId).into(detailedImg);
                }
            }
            
            checkIfAlreadyInCart();
        }

        addItem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (totalQuantity < 10) {
                    totalQuantity++;
                    quantity.setText(String.valueOf(totalQuantity));
                }
            }
        });

        removeItem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (totalQuantity > 1) {
                    totalQuantity--;
                    quantity.setText(String.valueOf(totalQuantity));
                }
            }
        });

        addToCart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (auth.getCurrentUser() != null) {
                    if (isAlreadyInCart) {
                        removeFromCart();
                    } else {
                        addedToCart();
                    }
                } else {
                    Toast.makeText(DetailedActivity.this, "Please Login First", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void checkIfAlreadyInCart() {
        if (auth.getCurrentUser() == null || popularModel == null) return;

        database.getReference().child("AddToCart").child(auth.getCurrentUser().getUid())
                .addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        for (DataSnapshot ds : snapshot.getChildren()) {
                            String name = ds.child("productName").getValue(String.class);
                            if (name != null && name.equals(popularModel.getName())) {
                                isAlreadyInCart = true;
                                cartItemId = ds.getKey();
                                addToCart.setText("Remove from Cart");
                                addToCart.setBackgroundTintList(android.content.res.ColorStateList.valueOf(android.graphics.Color.RED));
                                break;
                            }
                        }
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {}
                });
    }

    private void removeFromCart() {
        if (auth.getCurrentUser() == null || cartItemId.isEmpty()) return;

        database.getReference().child("AddToCart").child(auth.getCurrentUser().getUid())
                .child(cartItemId).removeValue().addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        Toast.makeText(DetailedActivity.this, "Removed from Cart", Toast.LENGTH_SHORT).show();
                        isAlreadyInCart = false;
                        addToCart.setText("Add to Cart");
                        addToCart.setBackgroundTintList(android.content.res.ColorStateList.valueOf(getResources().getColor(R.color.sea_green_500)));
                    }
                });
    }

    private void addedToCart() {
        if (auth.getCurrentUser() == null) return;
        
        String saveCurrentTime, saveCurrentDate;
        Calendar calForDate = Calendar.getInstance();

        SimpleDateFormat currentDate = new SimpleDateFormat("MM MMM, yyyy");
        saveCurrentDate = currentDate.format(calForDate.getTime());

        SimpleDateFormat currentTime = new SimpleDateFormat("HH:mm:ss a");
        saveCurrentTime = currentTime.format(calForDate.getTime());

        final HashMap<String, Object> cartMap = new HashMap<>();

        cartMap.put("productName", popularModel.getName());
        cartMap.put("productPrice", price.getText().toString());
        cartMap.put("currentDate", saveCurrentDate);
        cartMap.put("currentTime", saveCurrentTime);
        cartMap.put("totalQuantity", quantity.getText().toString());
        cartMap.put("totalPrice", (int)(totalPrice * totalQuantity));
        
        Toast.makeText(DetailedActivity.this, "Added to Cart", Toast.LENGTH_SHORT).show();
        
        // Add to Firebase
        database.getReference().child("AddToCart").child(auth.getCurrentUser().getUid())
                .push()
                .setValue(cartMap);
        
        finish();
    }
}
