package com.example.appcompatactivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

public class ProfileFragment extends Fragment {

    public ProfileFragment() {
        super(R.layout.fragment_profile); // Đảm bảo layout này tồn tại
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        Button btnEditProfile = view.findViewById(R.id.btnEditProfile);
        Button btnHistory = view.findViewById(R.id.btnHistory);
        Button btnSettings = view.findViewById(R.id.btnSettings);

        btnEditProfile.setOnClickListener(v ->
                Navigation.findNavController(view).navigate(R.id.action_profileFragment_to_editProfileFragment)
        );


    }
}
