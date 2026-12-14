# HabitFlow 🚀 - Android Habit Tracking Application

HabitFlow is a comprehensive Android habit tracking application developed using **Java** and **XML** for Android Studio. It combines the core authentication and architectural requirements of **Assignment 2** with the advanced UI components, data source integration, menus, and navigation features of **Assignment 3**.

---

## 📋 Assignment 2 & 3 Feature Checklist

| Feature Category | Requirement | Implementation Status |
| :--- | :--- | :--- |
| **Language & Platform** | Java & XML (Android SDK) | ✅ Implemented (`com.example.habit_02`) |
| **Authentication (Assignment 2)** | Login & Registration with SQLite persistence | ✅ Implemented (`LoginActivity`, `RegisterActivity`) |
| **Adapters & Data Display** | Custom RecyclerView Adapter (`HabitAdapter`) | ✅ Implemented (`item_habit.xml`) |
| **Data Source Integration** | Persistent SQLite Database (`DatabaseHelper`) | ✅ Implemented (Users & Habits CRUD) |
| **Options Menu** | App-level actions in Toolbar | ✅ Implemented (`options_menu.xml`) |
| **Context Menu** | Item-specific long-press actions | ✅ Implemented (`Edit` / `Delete`) |
| **Popup Menu** | Three-dot card options menu | ✅ Implemented (`habit_popup_menu.xml`) |
| **Tab Navigation** | `TabLayout` + `ViewPager2` filter tabs | ✅ Implemented (*All*, *Daily*, *Weekly*, *Completed*) |
| **Navigation Drawer** | `DrawerLayout` + `NavigationView` side menu | ✅ Implemented (`nav_drawer_menu.xml`) |

---

## 🛠️ Technical Architecture & Project Structure

```text
com.example.habit_02/
├── Habit.java                 # Data model class for Habits (Serializable)
├── DatabaseHelper.java        # SQLite database helper for user accounts and habits
├── HabitAdapter.java          # Custom RecyclerView Adapter with popup & context menus
├── HabitPagerAdapter.java     # FragmentStateAdapter for ViewPager2 tab navigation
├── HabitListFragment.java     # Fragment displaying filtered habit lists per tab
├── LoginActivity.java         # Assignment 2 authentication login screen
├── RegisterActivity.java      # Assignment 2 user registration screen
├── AddHabitActivity.java      # Activity for creating and editing habits
└── MainActivity.java          # Main container hosting Drawer, Toolbar, Tabs, and FAB
```

---

## 📱 Navigation & User Flow

1. **Authentication Flow**:
   - Users launch the app into `[LoginActivity](file:///E:/Habit_02/app/src/main/java/com/example/habit_02/LoginActivity.java)`. New users can register via `[RegisterActivity](file:///E:/Habit_02/app/src/main/java/com/example/habit_02/RegisterActivity.java)`. Credentials are securely stored and verified against the SQLite database (`[DatabaseHelper](file:///E:/Habit_02/app/src/main/java/com/example/habit_02/DatabaseHelper.java)`).

2. **Dashboard & Navigation Drawer**:
   - Upon login, users enter `[MainActivity](file:///E:/Habit_02/app/src/main/java/com/example/habit_02/MainActivity.java)`.
   - The **Navigation Drawer** provides access to *Dashboard*, *Add New Habit*, *Analytics*, *Settings*, and *Logout*.
   - The **Options Menu** in the Toolbar provides quick access to Search, Settings, About, and Logout.

3. **Tab Navigation**:
   - Four tabs (*All*, *Daily*, *Weekly*, and *Completed*) powered by `[TabLayout](file:///E:/Habit_02/app/src/main/res/layout/activity_main.xml)` and `[ViewPager2](file:///E:/Habit_02/app/src/main/java/com/example/habit_02/HabitPagerAdapter.java)` allow users to instantly switch habit views.

4. **Adapters & Menus**:
   - Habits are rendered via `[HabitAdapter](file:///E:/Habit_02/app/src/main/java/com/example/habit_02/HabitAdapter.java)` inside a `RecyclerView`.
   - Users can check off habits directly, open the **Popup Menu** (three-dot button) to Toggle Completion, Edit, or Delete, or use long-click **Context Menu** actions.

---

## 🚀 How to Build and Run

1. Open the project folder (`E:/Habit_02`) in **Android Studio**.
2. Wait for Gradle sync to complete.
3. Connect an Android device or start an Android Emulator (API 24+).
4. Click the **Run** button (`Shift + F10`) to deploy and execute the application.
