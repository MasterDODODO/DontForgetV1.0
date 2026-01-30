package com.example.myapplication;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;
import com.example.myapplication.databinding.FragmentSettingsBinding;
import java.util.Calendar;

public class SettingsFragment extends Fragment {

    private FragmentSettingsBinding binding;
    private int templateType = 0;
    private String selectedDate = "";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentSettingsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        if (getArguments() != null) {
            templateType = getArguments().getInt("templateType", 0);
        }

        setupUIByTemplate();

        binding.cardDatePicker.setOnClickListener(v -> showDatePicker());

        binding.btnSave.setOnClickListener(v -> {
            String title = binding.tilTitle.getEditText().getText().toString();
            if (title.isEmpty() || selectedDate.isEmpty()) {
                Toast.makeText(getContext(), "请填写完整信息", Toast.LENGTH_SHORT).show();
                return;
            }

            Reminder reminder = new Reminder(title, selectedDate, "High Priority", templateType);
            
            // 永久保存到数据库
            AppDatabase.getInstance(requireContext()).reminderDao().insert(reminder);
            
            Toast.makeText(getContext(), "保存成功", Toast.LENGTH_SHORT).show();
            NavHostFragment.findNavController(this).popBackStack(R.id.HomeFragment, false);
        });
    }

    private void setupUIByTemplate() {
        switch (templateType) {
            case 0: // Birthday
                binding.ivTemplateIcon.setImageResource(android.R.drawable.ic_menu_today);
                binding.ivTemplateIcon.setColorFilter(getResources().getColor(R.color.accent_birthday));
                binding.tilTitle.setHint("联系人");
                binding.tvDateLabel.setText("生日日期");
                break;
            case 1: // Medicine
                binding.ivTemplateIcon.setImageResource(android.R.drawable.ic_menu_view);
                binding.ivTemplateIcon.setColorFilter(getResources().getColor(R.color.accent_medicine));
                binding.tilTitle.setHint("药品名称");
                binding.tvDateLabel.setText("服药日期");
                break;
            case 2: // Meeting
                binding.ivTemplateIcon.setImageResource(android.R.drawable.ic_menu_agenda);
                binding.ivTemplateIcon.setColorFilter(getResources().getColor(R.color.accent_blue));
                binding.tilTitle.setHint("会议主题");
                binding.tvDateLabel.setText("会议日期");
                break;
            default: // Custom
                binding.ivTemplateIcon.setImageResource(android.R.drawable.ic_menu_add);
                binding.ivTemplateIcon.setColorFilter(getResources().getColor(R.color.text_secondary));
                binding.tilTitle.setHint("事项内容");
                binding.tvDateLabel.setText("执行日期");
                break;
        }
    }

    private void showDatePicker() {
        Calendar calendar = Calendar.getInstance();
        new DatePickerDialog(getContext(), (view, year, month, dayOfMonth) -> {
            selectedDate = year + "-" + (month + 1) + "-" + dayOfMonth;
            binding.tvDateValue.setText(selectedDate);
        }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH)).show();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}