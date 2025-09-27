package com.example.appcompatactivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;

public class ConfirmPaymentFragment extends Fragment {

    public ConfirmPaymentFragment() {
        super(R.layout.fragment_confirm_payment); // Đảm bảo layout này tồn tại
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Lấy NavController từ view
        NavController navController = Navigation.findNavController(view);

        // Ánh xạ nút từ layout
        Button btnGoToProfile = view.findViewById(R.id.btnProfile);

        // Thiết lập sự kiện điều hướng đến ProfileFragment
        btnGoToProfile.setOnClickListener(v ->
                navController.navigate(R.id.action_confirmPaymentFragment_to_profileFragment)
        );
    }
}
