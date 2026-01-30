package com.example.myapplication;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.myapplication.databinding.FragmentHomeBinding;
import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {

    private FragmentHomeBinding binding;
    private List<Reminder> reminderList = new ArrayList<>();
    private ReminderAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentHomeBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        setupRecyclerView();
        loadReminders();
        setupSwipeToDelete();
    }

    private void setupRecyclerView() {
        adapter = new ReminderAdapter(reminderList);
        binding.recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.recyclerView.setAdapter(adapter);
    }

    private void loadReminders() {
        List<Reminder> savedReminders = AppDatabase.getInstance(requireContext()).reminderDao().getAllReminders();
        reminderList.clear();
        reminderList.addAll(savedReminders);
        adapter.notifyDataSetChanged();
        updateEmptyView();
    }

    private void setupSwipeToDelete() {
        // 设置只允许向左滑动 (ItemTouchHelper.LEFT)
        ItemTouchHelper.SimpleCallback swipeHandler = new ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.LEFT) {
            @Override
            public boolean onMove(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder, @NonNull RecyclerView.ViewHolder target) {
                return false;
            }

            @Override
            public void onSwiped(@NonNull RecyclerView.ViewHolder viewHolder, int direction) {
                int position = viewHolder.getAdapterPosition();
                
                // 弹出确认对话框
                new AlertDialog.Builder(requireContext())
                        .setTitle("确认删除")
                        .setMessage("确定要删除这条提醒吗？")
                        .setPositiveButton("删除", (dialog, which) -> {
                            Reminder reminderToDelete = adapter.getReminderAt(position);
                            // 从数据库删除
                            AppDatabase.getInstance(requireContext()).reminderDao().delete(reminderToDelete);
                            // 从界面列表删除
                            adapter.removeReminder(position);
                            updateEmptyView();
                            Toast.makeText(getContext(), "已删除", Toast.LENGTH_SHORT).show();
                        })
                        .setNegativeButton("取消", (dialog, which) -> {
                            // 如果取消，通知适配器刷新该项，让它滑回去
                            adapter.notifyItemChanged(position);
                        })
                        .setCancelable(false) // 防止点空白处对话框消失但条目被滑走
                        .show();
            }
        };

        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(swipeHandler);
        itemTouchHelper.attachToRecyclerView(binding.recyclerView);
    }

    private void updateEmptyView() {
        if (reminderList.isEmpty()) {
            binding.tvNoReminders.setVisibility(View.VISIBLE);
            binding.recyclerView.setVisibility(View.GONE);
        } else {
            binding.tvNoReminders.setVisibility(View.GONE);
            binding.recyclerView.setVisibility(View.VISIBLE);
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}