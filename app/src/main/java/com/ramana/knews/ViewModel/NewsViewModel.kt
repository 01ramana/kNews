package com.ramana.knews.ViewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.ramana.knews.Model.NewsResponse
import com.ramana.knews.Repository.NewsRepository
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class NewsViewModel : ViewModel() {
    private val repository = NewsRepository()

    private val _news = MutableLiveData<NewsResponse?>()
    val news: LiveData<NewsResponse?> get() = _news

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> get() = _error

    fun fetchNews(country: String = "us") {
        repository.getTopHeadlines(country, "048206daab744a9baa5aff61b05c7567")
            .enqueue(object : Callback<NewsResponse> {
                override fun onResponse(
                    call: Call<NewsResponse>,
                    response: Response<NewsResponse>
                ) {
                    if (response.isSuccessful) {
                        val newsResponse = response.body()
                        _news.postValue(newsResponse)
                    } else {
                        val errorMsg = "Error: ${response.code()} - ${response.message()}"
                        _error.postValue(errorMsg)
                    }
                }

                override fun onFailure(call: Call<NewsResponse>, t: Throwable) {
                    val errorMsg = "Network error: ${t.message}"
                    _error.postValue(errorMsg)
                    t.printStackTrace()
                }
            })
    }
}