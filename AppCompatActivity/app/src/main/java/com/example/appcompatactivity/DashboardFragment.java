package com.example.appcompatactivity;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;

public class DashboardFragment extends Fragment {

    public DashboardFragment() {
        super(R.layout.fragment_dashboard); // Đảm bảo layout này tồn tại
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_dashboard, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        NavController navController = Navigation.findNavController(view);

        // Ánh xạ các nút từ layout
        Button btnProfile = view.findViewById(R.id.btnProfile);
        Button btnPayment = view.findViewById(R.id.btnPayment);
        Button btnHistory = view.findViewById(R.id.btnHistory);
        Button btnSettings = view.findViewById(R.id.btnSettings);
        Button btnBack = view.findViewById(R.id.btnBack); // nếu có nút quay lại

        // Điều hướng đến các Fragment tương ứng
        btnProfile.setOnClickListener(v ->
                navController.navigate(R.id.action_dashboardFragment_to_profileFragment)
        );

        btnPayment.setOnClickListener(v ->
                navController.navigate(R.id.action_dashboardFragment_to_paymentMethodFragment)
        );

        btnHistory.setOnClickListener(v ->
                navController.navigate(R.id.action_dashboardFragment_to_historyFragment)
        );

        btnSettings.setOnClickListener(v ->
                navController.navigate(R.id.action_dashboardFragment_to_settingsFragment)
        );

        // Xử lý nút quay lại
        btnBack.setOnClickListener(v -> {
            if (!navController.popBackStack()) {
                requireActivity().finish();
            }
        });
    }
}
