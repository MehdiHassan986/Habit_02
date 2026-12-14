package com.example.habit_02;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class HabitListFragment extends Fragment implements HabitAdapter.OnHabitActionListener {

    private static final String ARG_TAB_TYPE = "tab_type";
    private String tabType;
    private DatabaseHelper dbHelper;
    private HabitAdapter adapter;
    private List<Habit> habitList;
    private TextView tvEmpty;
    private String username;

    public static HabitListFragment newInstance(String tabType) {
        HabitListFragment fragment = new HabitListFragment();
        Bundle args = new Bundle();
        args.putString(ARG_TAB_TYPE, tabType);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            tabType = getArguments().getString(ARG_TAB_TYPE);
        }
        dbHelper = new DatabaseHelper(requireContext());
        SharedPreferences prefs = requireActivity().getSharedPreferences("HabitPrefs", Context.MODE_PRIVATE);
        username = prefs.getString("current_user", "default");
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_habit_list, container, false);

        RecyclerView recyclerView = view.findViewById(R.id.recyclerViewHabits);
        tvEmpty = view.findViewById(R.id.tvEmpty);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        habitList = new ArrayList<>();
        adapter = new HabitAdapter(habitList, this);
        recyclerView.setAdapter(adapter);

        loadHabits();

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        loadHabits();
    }

    public void loadHabits() {
        if (dbHelper == null) return;
        List<Habit> allHabits = dbHelper.getAllHabits(username);
        habitList.clear();

        for (Habit h : allHabits) {
            if ("Daily".equals(tabType) && !"Daily".equalsIgnoreCase(h.getFrequency())) continue;
            if ("Weekly".equals(tabType) && !"Weekly".equalsIgnoreCase(h.getFrequency())) continue;
            if ("Completed".equals(tabType) && !h.isCompleted()) continue;
            habitList.add(h);
        }

        if (adapter != null) {
            adapter.updateData(habitList);
        }

        if (tvEmpty != null) {
            if (habitList.isEmpty()) {
                tvEmpty.setVisibility(View.VISIBLE);
            } else {
                tvEmpty.setVisibility(View.GONE);
            }
        }
    }

    @Override
    public void onToggleComplete(Habit habit) {
        dbHelper.updateHabit(habit);
        loadHabits();
    }

    @Override
    public void onEditHabit(Habit habit) {
        Intent intent = new Intent(getContext(), AddHabitActivity.class);
        intent.putExtra("habit", habit);
        startActivity(intent);
    }

    @Override
    public void onDeleteHabit(Habit habit) {
        dbHelper.deleteHabit(habit.getId());
        loadHabits();
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        // Context menu handling from RecyclerView adapter position
        int position = adapter != null ? adapter.getPositionClicked() : -1;
        if (position >= 0 && position < habitList.size()) {
            Habit habit = habitList.get(position);
            if (item.getItemId() == 101) { // Edit
                onEditHabit(habit);
                return true;
            } else if (item.getItemId() == 102) { // Delete
                onDeleteHabit(habit);
                return true;
            }
        }
        return super.onContextItemSelected(item);
    }
}
