package com.example.appcompatactivity;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class HistoryFragment extends Fragment {

    public HistoryFragment() {
        super(R.layout.fragment_history); // Gắn layout trực tiếp
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        // Nếu cần xử lý logic, thêm tại đây
        // Ví dụ: tải danh sách từ cơ sở dữ liệu hoặc API
    }
}
