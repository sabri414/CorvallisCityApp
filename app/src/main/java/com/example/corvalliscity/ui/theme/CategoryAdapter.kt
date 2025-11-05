/*
Name: Sabri Abounozha
abounozs@oregonstate.edu / Oregon State University
CS 492 / Mobile Software Development
 */
package com.example.corvalliscity.ui.theme

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.corvalliscity.R
import com.example.corvalliscity.model.Category

class CategoryAdapter(private val categories: List<Category>) : RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder>() {

    class CategoryViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val categoryNameTextView: TextView = view.findViewById(R.id.categoryNameTextView)
        val categoryImageView: ImageView = view.findViewById(R.id.categoryImageView)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_category, parent, false)
        return CategoryViewHolder(view)
    }

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        val category = categories[position]
        holder.categoryNameTextView.text = category.name
        holder.categoryImageView.setImageResource(category.imageResource)


        holder.itemView.setOnClickListener {

        }
    }

    override fun getItemCount(): Int = categories.size
}