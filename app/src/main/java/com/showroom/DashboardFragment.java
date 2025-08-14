package com.showroom;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

public class DashboardFragment extends Fragment {

    CardView m1, m2, m3, m4;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.activity_dashboard_fragment, container, false);

        m1 = view.findViewById(R.id.card_m1);
        m2 = view.findViewById(R.id.card_m2);
        m3 = view.findViewById(R.id.card_m3);
        m4 = view.findViewById(R.id.card_m4);

        m1.setOnClickListener(v -> Toast.makeText(getContext(), "Registration", Toast.LENGTH_SHORT).show());
        m2.setOnClickListener(v -> Toast.makeText(getContext(), "List of Registration", Toast.LENGTH_SHORT).show());
        m3.setOnClickListener(v -> Toast.makeText(getContext(), "Available Bikes", Toast.LENGTH_SHORT).show());
        m4.setOnClickListener(v -> Toast.makeText(getContext(), "Settings", Toast.LENGTH_SHORT).show());

        return view;
    }
}
