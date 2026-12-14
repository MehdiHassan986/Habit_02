package com.example.habit_02;

import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.PopupMenu;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class HabitAdapter extends RecyclerView.Adapter<HabitAdapter.HabitViewHolder> {

    private List<Habit> habitList;
    private final OnHabitActionListener listener;
    private int positionClicked;

    public interface OnHabitActionListener {
        void onToggleComplete(Habit habit);
        void onEditHabit(Habit habit);
        void onDeleteHabit(Habit habit);
    }

    public HabitAdapter(List<Habit> habitList, OnHabitActionListener listener) {
        this.habitList = habitList;
        this.listener = listener;
    }

    public int getPositionClicked() {
        return positionClicked;
    }

    @NonNull
    @Override
    public HabitViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_habit, parent, false);
        return new HabitViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HabitViewHolder holder, int position) {
        Habit habit = habitList.get(position);
        holder.tvTitle.setText(habit.getTitle());
        holder.tvDescription.setText(habit.getDescription());
        holder.tvCategory.setText(habit.getCategory());
        holder.tvFrequency.setText(habit.getFrequency());
        holder.cbComplete.setChecked(habit.isCompleted());

        holder.cbComplete.setOnClickListener(v -> {
            habit.setCompleted(holder.cbComplete.isChecked());
            if (listener != null) {
                listener.onToggleComplete(habit);
            }
        });

        holder.itemView.setOnLongClickListener(v -> {
            positionClicked = holder.getAbsoluteAdapterPosition();
            return false; // let context menu handle
        });

        holder.btnMenu.setOnClickListener(v -> {
            PopupMenu popupMenu = new PopupMenu(v.getContext(), v);
            popupMenu.inflate(R.menu.habit_popup_menu);
            popupMenu.setOnMenuItemClickListener(item -> {
                int itemId = item.getItemId();
                if (itemId == R.id.action_toggle_status) {
                    habit.setCompleted(!habit.isCompleted());
                    if (listener != null) listener.onToggleComplete(habit);
                    notifyItemChanged(position);
                    return true;
                } else if (itemId == R.id.action_edit) {
                    if (listener != null) listener.onEditHabit(habit);
                    return true;
                } else if (itemId == R.id.action_delete) {
                    if (listener != null) listener.onDeleteHabit(habit);
                    return true;
                }
                return false;
            });
            popupMenu.show();
        });
    }

    @Override
    public int getItemCount() {
        return habitList.size();
    }

    public void updateData(List<Habit> newHabits) {
        this.habitList = newHabits;
        notifyDataSetChanged();
    }

    public static class HabitViewHolder extends RecyclerView.ViewHolder implements View.OnCreateContextMenuListener {
        TextView tvTitle, tvDescription, tvCategory, tvFrequency;
        CheckBox cbComplete;
        ImageButton btnMenu;

        public HabitViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvHabitTitle);
            tvDescription = itemView.findViewById(R.id.tvHabitDescription);
            tvCategory = itemView.findViewById(R.id.tvHabitCategory);
            tvFrequency = itemView.findViewById(R.id.tvHabitFrequency);
            cbComplete = itemView.findViewById(R.id.cbHabitComplete);
            btnMenu = itemView.findViewById(R.id.btnHabitMenu);

            itemView.setOnCreateContextMenuListener(this);
        }

        @Override
        public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
            menu.setHeaderTitle("Habit Actions");
            menu.add(this.getAbsoluteAdapterPosition(), 101, 0, "Edit");
            menu.add(this.getAbsoluteAdapterPosition(), 102, 1, "Delete");
        }
    }
}
