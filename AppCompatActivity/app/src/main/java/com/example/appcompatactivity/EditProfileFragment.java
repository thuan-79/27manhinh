package com.example.appcompatactivity;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

public class EditProfileFragment extends Fragment {

    public EditProfileFragment() {
        super(R.layout.fragment_edit_profile);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        EditText editNewName = view.findViewById(R.id.edtNewName);
        EditText editNewEmail = view.findViewById(R.id.edtNewEmail);
        EditText editPhone = view.findViewById(R.id.editTextPhone);
        Button btnSaveChanges = view.findViewById(R.id.btnSaveChanges);

        btnSaveChanges.setOnClickListener(v -> {
            String name = editNewName.getText().toString().trim();
            String email = editNewEmail.getText().toString().trim();
            String phone = editPhone.getText().toString().trim();

            if (name.isEmpty() || email.isEmpty()) {
                Toast.makeText(getContext(), "Vui lòng nhập đầy đủ tên và email", Toast.LENGTH_SHORT).show();
            } else {
                String message = "Thông tin đã được lưu. Cảm ơn bạn, '" + name + "'";
                Toast.makeText(getContext(), message, Toast.LENGTH_LONG).show();

                // Quay lại màn hình trước (nếu cần)
                Navigation.findNavController(view).popBackStack();
            }
        });
    }
}
