package com.example.appcompatactivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;

public class BankLoginFragment extends Fragment {

    public BankLoginFragment() {
        super(R.layout.fragment_bank_login); // Đảm bảo layout này tồn tại
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Lấy NavController từ view
        NavController navController = Navigation.findNavController(view);

        // Ánh xạ nút xác nhận thanh toán
        Button btnConfirmPayment = view.findViewById(R.id.btnConfirmPayment);

        // Điều hướng đến ConfirmPaymentFragment
        btnConfirmPayment.setOnClickListener(v ->
                navController.navigate(R.id.action_bankLoginFragment_to_confirmPaymentFragment)
        );
    }
}
