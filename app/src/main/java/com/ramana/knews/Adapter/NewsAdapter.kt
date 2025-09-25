package com.ramana.knews.Adapter

import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.ramana.knews.databinding.ItemArticleBinding
import com.ramana.knews.Model.Article
import com.ramana.knews.R

class NewsAdapter(private val articles: MutableList<Article>) :
    RecyclerView.Adapter<NewsAdapter.NewsViewHolder>() {

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NewsViewHolder {
        val binding = ItemArticleBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return NewsViewHolder(binding)
    }

    inner class NewsViewHolder(private val binding: ItemArticleBinding): RecyclerView.ViewHolder(binding.root){
        fun bind(article: Article){
            binding.titleText.text = article.title ?: "No Title"
            binding.descriptionText.text = article.description ?: "No Description"
            binding.sourceText.text = article.source.name ?: "Unknown Source"
            binding.authorText.text = article.author ?: "Unknown Author"
            binding.publishedAtText.text = article.publishedAt ?: ""

            val imageUrl = article.urlToImage

            if (!imageUrl.isNullOrEmpty()) {
                binding.articleImage.visibility = View.VISIBLE
                Glide.with(binding.root.context)
                    .load(imageUrl)
                    .diskCacheStrategy(DiskCacheStrategy.ALL)
                    .centerCrop()
                    .into(binding.articleImage)
            } else {
                binding.articleImage.visibility = View.GONE
            }

            binding.root.setOnClickListener {
                val context = binding.root.context
                val articleUrl = article.url

                if (!articleUrl.isNullOrEmpty()) {
                    try {
                        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(articleUrl))
                        context.startActivity(intent)
                    } catch (e: Exception) {
                        Toast.makeText(context, "Unable to open article", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    Toast.makeText(context, "Article URL not available", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    override fun onBindViewHolder(holder: NewsViewHolder, position: Int) {
        holder.bind(articles[position])
    }

    override fun getItemCount() = articles.size

    fun updateNews(newArticles: List<Article>) {
        articles.clear()
        articles.addAll(newArticles)
        notifyDataSetChanged()
    }
}