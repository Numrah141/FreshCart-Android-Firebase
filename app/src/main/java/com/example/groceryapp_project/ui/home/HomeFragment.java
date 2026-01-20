package com.example.groceryapp_project.ui.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.groceryapp_project.R;
import com.example.groceryapp_project.adapters.CategoryAdapter;
import com.example.groceryapp_project.adapters.PopularAdapter;
import com.example.groceryapp_project.databinding.FragmentHomeBinding;
import com.example.groceryapp_project.models.CategoryModel;
import com.example.groceryapp_project.models.PopularModel;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {

    private FragmentHomeBinding binding;
    private RecyclerView catRec, popRec;
    private FirebaseDatabase database;

    // Adapter lists
    private List<CategoryModel> categoryList;
    private List<PopularModel> popularList;

    private CategoryAdapter categoryAdapter;
    private PopularAdapter popularAdapter;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

        binding = FragmentHomeBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        // Init Firebase
        database = FirebaseDatabase.getInstance();

        catRec = binding.catRec;
        popRec = binding.popRec;

        // Setup Layout Managers
        catRec.setLayoutManager(new LinearLayoutManager(getActivity(), RecyclerView.HORIZONTAL, false));
        popRec.setLayoutManager(new androidx.recyclerview.widget.GridLayoutManager(getActivity(), 2)); // Vertical Grid

        // Init Lists
        categoryList = new ArrayList<>();
        popularList = new ArrayList<>();

        // Init Adapters
        categoryAdapter = new CategoryAdapter(getActivity(), categoryList);
        catRec.setAdapter(categoryAdapter);

        popularAdapter = new PopularAdapter(getActivity(), popularList);
        popRec.setAdapter(popularAdapter);

        // Fetch Data from Firebase
        fetchCategories();
        fetchPopularProducts();

        return root;
    }

    private void fetchCategories() {
        database.getReference().child("Category").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                List<CategoryModel> tempList = new ArrayList<>();
                if (snapshot.exists()) {
                     for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                         CategoryModel categoryModel = dataSnapshot.getValue(CategoryModel.class);
                         // Validate data
                         if (categoryModel != null && categoryModel.getName() != null && !categoryModel.getName().isEmpty()) {
                             tempList.add(categoryModel);
                         }
                     }
                }
                
                if (!tempList.isEmpty()) {
                     categoryList.clear();
                     categoryList.addAll(tempList);
                     categoryAdapter.notifyDataSetChanged();
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(getActivity(), "Category Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void fetchPopularProducts() {
        database.getReference().child("PopularProducts").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                List<PopularModel> tempList = new ArrayList<>();
                if (snapshot.exists()) {
                    for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                        PopularModel popularModel = dataSnapshot.getValue(PopularModel.class);
                         // Validate data
                         if (popularModel != null && popularModel.getName() != null && !popularModel.getName().isEmpty()) {
                             tempList.add(popularModel);
                         }
                    }
                }
                
                if (!tempList.isEmpty()) {
                    popularList.clear();
                    popularList.addAll(tempList);
                    popularAdapter.notifyDataSetChanged();
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(getActivity(), "Product Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}