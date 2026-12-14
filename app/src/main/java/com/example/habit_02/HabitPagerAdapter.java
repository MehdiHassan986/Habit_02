package com.example.habit_02;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class HabitPagerAdapter extends FragmentStateAdapter {

    public HabitPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 1:
                return HabitListFragment.newInstance("Daily");
            case 2:
                return HabitListFragment.newInstance("Weekly");
            case 3:
                return HabitListFragment.newInstance("Completed");
            case 0:
            default:
                return HabitListFragment.newInstance("All");
        }
    }

    @Override
    public int getItemCount() {
        return 4;
    }
}
