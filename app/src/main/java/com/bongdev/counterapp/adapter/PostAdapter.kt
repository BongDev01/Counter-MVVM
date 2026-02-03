package com.bongdev.counterapp.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView
import com.bongdev.counterapp.R
import com.bongdev.counterapp.model.Post

class PostAdapter(context: Context, private val posts: List<Post>) :
    ArrayAdapter<Post>(context, R.layout.item_post, posts) {
    
    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context).inflate(
            R.layout.item_post,
            parent,
            false
        )
        
        val post = posts[position]
        
        val titleTextView = view.findViewById<TextView>(R.id.postTitle)
        val bodyTextView = view.findViewById<TextView>(R.id.postBody)
        val idTextView = view.findViewById<TextView>(R.id.postId)
        
        titleTextView.text = post.title
        bodyTextView.text = post.body
        idTextView.text = "ID: ${post.id}"
        
        return view
    }
}
