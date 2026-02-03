package com.bongdev.counterapp

import android.os.Bundle
import android.view.View
import android.widget.ListView
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bongdev.counterapp.adapter.PostAdapter
import com.bongdev.counterapp.viewmodel.PostViewModel

class MainActivity : AppCompatActivity() {
    private lateinit var postsListView: ListView
    private lateinit var progressBar: ProgressBar
    private lateinit var errorText: TextView
    
    private val postViewModel: PostViewModel by viewModels()
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        
        // Initialize views
        postsListView = findViewById(R.id.postsListView)
        progressBar = findViewById(R.id.progressBar)
        errorText = findViewById(R.id.errorText)
        
        // Observe ViewModel data
        observeViewModel()
    }
    
    private fun observeViewModel() {
        // Observe posts data
        postViewModel.posts.observe(this) { posts ->
            if (posts.isNotEmpty()) {
                val adapter = PostAdapter(this, posts)
                postsListView.adapter = adapter
                postsListView.visibility = View.VISIBLE
            }
        }
        
        // Observe loading state
        postViewModel.isLoading.observe(this) { isLoading ->
            progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
            postsListView.visibility = if (isLoading) View.GONE else View.VISIBLE
        }
        
        // Observe error state
        postViewModel.error.observe(this) { error ->
            if (error != null) {
                errorText.text = error
                errorText.visibility = View.VISIBLE
                postsListView.visibility = View.GONE
            } else {
                errorText.visibility = View.GONE
            }
        }
    }
}
