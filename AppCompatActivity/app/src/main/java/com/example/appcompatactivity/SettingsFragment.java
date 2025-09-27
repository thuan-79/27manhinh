package com.example.appcompatactivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Switch;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class SettingsFragment extends Fragment {

    public SettingsFragment() {
        super(R.layout.fragment_settings);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        Switch switchNotifications = view.findViewById(R.id.switchNotifications);
        Switch switchDarkMode = view.findViewById(R.id.switchDarkMode);

        switchNotifications.setOnCheckedChangeListener((buttonView, isChecked) -> {
            String msg = isChecked ? "Thông báo đã bật" : "Thông báo đã tắt";
            Toast.makeText(getContext(), msg, Toast.LENGTH_SHORT).show();
        });

        switchDarkMode.setOnCheckedChangeListener((buttonView, isChecked) -> {
            String msg = isChecked ? "Chế độ tối đã bật" : "Chế độ tối đã tắt";
            Toast.makeText(getContext(), msg, Toast.LENGTH_SHORT).show();
        });
    }
}
