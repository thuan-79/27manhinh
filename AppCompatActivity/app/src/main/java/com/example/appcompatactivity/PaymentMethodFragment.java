package com.example.appcompatactivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;

public class PaymentMethodFragment extends Fragment {

    public PaymentMethodFragment() {
        super(R.layout.fragment_payment_method); // Đảm bảo layout này tồn tại
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Lấy NavController từ view
        NavController navController = Navigation.findNavController(view);

        // Ánh xạ các nút từ layout
        Button btnConfirmMethod = view.findViewById(R.id.btnConfirmMethod);
        Button btnChooseBank = view.findViewById(R.id.btnChooseBank); // nếu có nút chọn ngân hàng

        // Điều hướng đến màn hình xác nhận thanh toán
        btnConfirmMethod.setOnClickListener(v ->
                navController.navigate(R.id.action_bankLoginFragment_to_confirmPaymentFragment)
        );


    }
}
