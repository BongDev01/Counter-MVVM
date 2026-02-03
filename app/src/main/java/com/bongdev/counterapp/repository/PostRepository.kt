package com.bongdev.counterapp.repository

import com.bongdev.counterapp.model.Post
import com.bongdev.counterapp.network.RetrofitInstance

class PostRepository {
    private val api = RetrofitInstance.api
    
    suspend fun getPosts(): Result<List<Post>> {
        return try {
            val response = api.getPosts()
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Failed to fetch posts: ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
