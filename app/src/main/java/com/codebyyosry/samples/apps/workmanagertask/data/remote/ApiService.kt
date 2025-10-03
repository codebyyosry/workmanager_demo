package com.codebyyosry.samples.apps.workmanagertask.data.remote

import com.codebyyosry.samples.apps.workmanagertask.data.remote.model.Post
import retrofit2.Response
import retrofit2.http.GET

interface ApiService {

    @GET("posts/1")
    suspend fun getPost(): Response<Post>

}