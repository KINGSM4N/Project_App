package com.example.projectapp.worker

import android.content.Context
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import java.util.concurrent.TimeUnit

object ReminderScheduler {

    private const val DEMO_WORK_NAME = "meal_reminder_demo"
    private const val PERIODIC_WORK_NAME = "meal_reminder_periodic"

    fun schedule(context: Context) {
        val workManager = WorkManager.getInstance(context)

        val demoRequest = OneTimeWorkRequestBuilder<ReminderWorker>()
            .setInitialDelay(15, TimeUnit.SECONDS)
            .build()
        workManager.enqueueUniqueWork(
            DEMO_WORK_NAME,
            ExistingWorkPolicy.REPLACE,
            demoRequest
        )

        val periodicRequest = PeriodicWorkRequestBuilder<ReminderWorker>(15, TimeUnit.MINUTES)
            .build()
        workManager.enqueueUniquePeriodicWork(
            PERIODIC_WORK_NAME,
            ExistingPeriodicWorkPolicy.KEEP,
            periodicRequest
        )
    }

    fun cancel(context: Context) {
        val workManager = WorkManager.getInstance(context)
        workManager.cancelUniqueWork(DEMO_WORK_NAME)
        workManager.cancelUniqueWork(PERIODIC_WORK_NAME)
    }
}