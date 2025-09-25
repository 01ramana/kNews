package com.ramana.knews.Activity

import android.os.Bundle
import androidx.activity.viewModels


import androidx.appcompat.app.AppCompatActivity

import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.ramana.knews.Adapter.NewsAdapter
import com.ramana.knews.R
import com.ramana.knews.ViewModel.NewsViewModel
import com.ramana.knews.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var adapter: NewsAdapter
    private val newsViewModel: NewsViewModel by viewModels()

    private val binding: ActivityMainBinding by lazy {
        ActivityMainBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)


        adapter = NewsAdapter(mutableListOf())

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter

        newsViewModel.fetchNews("us")

        newsViewModel.news.observe(this) { response ->
            response?.let {
                adapter.updateNews(it.articles)
            }
        }


    }
}
