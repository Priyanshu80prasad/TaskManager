package com.priyanshu.taskmanager

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update


@Dao
abstract class TaskDao {
    @Insert
    abstract suspend fun insertTask(task: Task) : Long

    @Update
    abstract suspend fun updateTask(task: Task) : Int

    @Delete
    abstract suspend fun deleteTask(task: Task) : Int

    @Query("SELECT * FROM tasks ORDER BY id DESC")
    abstract suspend fun getAllTask() : List<Task>

    @Query("SELECT * FROM tasks WHERE id = :taskId")
    abstract suspend fun getTaskById(taskId: Int): Task?
}