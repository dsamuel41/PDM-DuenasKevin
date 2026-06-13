package com.dbhr.lab4

import android.app.Application
import com.dbhr.lab4.data.TaskDatabase

class TaskApplication : Application() {
    val database: TaskDatabase by lazy { TaskDatabase.getDatabase(this) }
}