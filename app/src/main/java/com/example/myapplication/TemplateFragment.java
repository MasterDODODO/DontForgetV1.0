package com.example.myapplication;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;
import com.example.myapplication.databinding.FragmentTemplateBinding;

public class TemplateFragment extends Fragment {

    private FragmentTemplateBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentTemplateBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.cardBirthday.setOnClickListener(v -> navigateToSettings(0));
        binding.cardMedicine.setOnClickListener(v -> navigateToSettings(1));
        binding.cardMeeting.setOnClickListener(v -> navigateToSettings(2));
        binding.cardCustom.setOnClickListener(v -> navigateToSettings(3));
    }

    private void navigateToSettings(int type) {
        Bundle bundle = new Bundle();
        bundle.putInt("templateType", type);
        NavHostFragment.findNavController(this).navigate(R.id.action_TemplateFragment_to_SettingsFragment, bundle);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}