package com.codebyyosry.samples.apps.workmanagertask

import android.content.Context
import android.util.Log
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.Data
import androidx.work.Worker
import androidx.work.WorkerParameters
import com.codebyyosry.samples.apps.workmanagertask.data.remote.ApiService
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import java.net.UnknownHostException

@HiltWorker
class CustomWorker @AssistedInject constructor(
    @Assisted private val apiService: ApiService,
    @Assisted context: Context,
    @Assisted workerParams: WorkerParameters
): CoroutineWorker(context, workerParams){
    override suspend fun doWork(): Result {
        return try {
            val response = apiService.getPost()
             if( response.isSuccessful){
                Log.d("CustomWorker", "Success!")
                Log.d("CustomWorker", "Id: ${response.body()?.id} Title: ${response.body()?.title} Body: ${response.body()?.body} ")
                Result.success()
            }else{
                Log.d("CustomWorker", "Retrying ...")
                Result.retry()
            }
        }catch (e: Exception){
            if( e is UnknownHostException){
                Log.d("CustomWorker", "Retrying ...")
                Result.retry()
            }else{
                Log.d("CustomWorker", "Error: ${e.message}")
                Result.failure(Data.Builder().putString("error", e.message).build())
            }
        }
    }
}