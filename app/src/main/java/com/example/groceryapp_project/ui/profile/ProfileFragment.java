package com.example.groceryapp_project.ui.profile;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.bumptech.glide.Glide;
import com.example.groceryapp_project.R;
import com.example.groceryapp_project.models.UserModel;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.HashMap;

import de.hdodenhof.circleimageview.CircleImageView;

public class ProfileFragment extends Fragment {

    CircleImageView profileImg;
    TextView name, email;
    EditText address, phone;
    Button update;

    FirebaseDatabase database;
    FirebaseAuth auth;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_profile, container, false);

        auth = FirebaseAuth.getInstance();
        database = FirebaseDatabase.getInstance();

        profileImg = root.findViewById(R.id.profile_img);
        name = root.findViewById(R.id.profile_name);
        email = root.findViewById(R.id.profile_email);
        address = root.findViewById(R.id.profile_address);
        phone = root.findViewById(R.id.profile_phone);
        update = root.findViewById(R.id.update_profile);

        database.getReference().child("Users").child(auth.getCurrentUser().getUid())
                .addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        UserModel user = snapshot.getValue(UserModel.class);
                        if(user != null) {
                            name.setText(user.getName());
                            email.setText(user.getEmail());
                            
                            // Optional: If we had profileImg or address in UserModel, we would set it here.
                            // For this "Professional" upgrade, we might assume these exist in a future schema,
                            // or we can strictly stick to what's in UserModel.
                            // Let's assume we want to update/add them.
                        }
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {

                    }
                });

        update.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Update logic (e.g., updating address/phone if we added fields)
                Toast.makeText(getContext(), "Update feature coming soon!", Toast.LENGTH_SHORT).show();
            }
        });

        return root;
    }
}
