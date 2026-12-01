package com.priyanshu.taskmanager

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(version = 1, entities = [Task::class])
abstract class Db : RoomDatabase(){

    abstract fun taskDao() : TaskDao
}