package com.example.myapplication;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.myapplication.databinding.ItemReminderBinding;
import java.util.List;

public class ReminderAdapter extends RecyclerView.Adapter<ReminderAdapter.ViewHolder> {

    private List<Reminder> reminders;

    public ReminderAdapter(List<Reminder> reminders) {
        this.reminders = reminders;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemReminderBinding binding = ItemReminderBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int viewType) {
        Reminder reminder = reminders.get(holder.getAdapterPosition());
        holder.binding.tvTitle.setText(reminder.title);
        holder.binding.tvTime.setText(reminder.time);
        holder.binding.tvPriority.setText(reminder.priority);
        
        // Update indicator color based on type/priority
        int colorRes;
        switch (reminder.type) {
            case 0: colorRes = R.color.accent_birthday; break;
            case 1: colorRes = R.color.accent_medicine; break;
            case 2: colorRes = R.color.accent_blue; break;
            default: colorRes = R.color.text_secondary; break;
        }
        holder.binding.priorityIndicator.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(holder.itemView.getContext().getResources().getColor(colorRes))
        );
    }

    @Override
    public int getItemCount() {
        return reminders.size();
    }

    public Reminder getReminderAt(int position) {
        return reminders.get(position);
    }

    public void removeReminder(int position) {
        reminders.remove(position);
        notifyItemRemoved(position);
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ItemReminderBinding binding;
        ViewHolder(ItemReminderBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}