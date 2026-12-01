Task Manager (Android)

A simple task manager app built with Kotlin, Fragments and Room (SQLite). Add tasks with a title, description, priority and a color tag, track them as Pending or Completed, and edit or delete them anytime.

Features
Add a task with title, description, priority (High / Medium / Low) and one of 5 colors
Home screen lists all tasks with title, description, priority, color strip and status (Pending / Completed)
Tap a task to open the detail screen
Mark a task as Completed or Pending
Edit an existing task (same form, pre-filled)
Delete a task with a confirmation dialog
Selected color is shown on the color picker (tick mark) and on the Save button
Data is stored locally, so tasks stay after closing the app
Tech Stack
Part	Used
Language	Kotlin
UI	XML layouts, ViewBinding, RecyclerView, Material FAB
Navigation	Single Activity + Fragments (FragmentManager, back stack)
Database	Room (SQLite), KSP
Async	Kotlin Coroutines (suspend DAO functions, lifecycleScope)
Min SDK	24
Screens
Screen	What it does
HomeFragment	Shows the task list and the "+" button
AddTaskFragment	Add a new task, or edit an existing one
TaskDetailFragment	Shows full task details with Complete/Pending, Edit and Delete
Project Structure
com.priyanshu.taskmanager
├── MainActivity.kt        # Single activity, holds the database, swaps fragments
├── Task.kt                # Room Entity (table: tasks)
├── TaskDao.kt             # Room DAO (insert, update, delete, queries)
├── Db.kt                  # Room Database
├── TaskAdapter.kt         # RecyclerView adapter for the task list
├── HomeFragment.kt
├── AddTaskFragment.kt
└── TaskDetailFragment.kt

res/layout
├── activity_main.xml
├── fragment_home.xml
├── fragment_add_task.xml
├── fragment_task_detail.xml
└── item_task.xml
How It Works
Home -> "+" -> Add Task -> Save (insert) -> back to Home (list reloads in onResume)
Home -> tap a task -> Detail -> Mark Completed / Pending
                             -> Edit (Add Task screen, pre-filled) -> Update
                             -> Delete (confirm dialog) -> back to Home

Only the task id is passed between screens. Detail and Edit screens read the latest task from the database, so they always show fresh data.

Database table: tasks
Column	Type	Notes
id	INTEGER	Primary key, auto-generated
title	TEXT	Task title
description	TEXT	Optional
priority	TEXT	High / Medium / Low
color	TEXT	Hex string, e.g. #E53935
done	INTEGER	0 = Pending, 1 = Completed
Getting Started
Clone the repository
bash
git clone https://github.com/<your-username>/TaskManager.git
Open it in Android Studio
Let Gradle sync finish
Run the app on an emulator or a physical device
Dependencies
kotlin

implementation("androidx.room:room-runtime:2.8.4")
implementation("androidx.room:room-ktx:2.8.4")
ksp("androidx.room:room-compiler:2.8.4")

ViewBinding is enabled in build.gradle.kts:

kotlin
buildFeatures {
    viewBinding = true
}
Note

If you change the Task entity (add or remove a field), increase the database version in Db.kt or uninstall the app once, otherwise Room throws an "identity hash" error.

