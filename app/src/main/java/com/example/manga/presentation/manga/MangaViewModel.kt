package com.example.manga.presentation.manga


import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.manga.domain.model.Manga
import com.example.manga.domain.repository.MangaRepository
import com.google.gson.JsonParseException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

class MangaViewModel(
    private val repository: MangaRepository
) : ViewModel() {

    private val _mangaList = MutableStateFlow<List<Manga>>(emptyList())
    val mangaList: StateFlow<List<Manga>> = _mangaList

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    private var currentPage = 1
    private var isLastPage = false
    private var isLoadingMore = false

    init {
        loadNextPage() // first load
    }

    fun loadNextPage() {
        if (isLoadingMore || isLastPage) return

        viewModelScope.launch {
            isLoadingMore = true
            _isLoading.value = currentPage == 1

            try {
                val newItems = repository.getMangaPage(currentPage)
                if (newItems.isNotEmpty()) {
                    _mangaList.value += newItems
                    currentPage++
                } else {
                    isLastPage = true
                }
            } catch (e: Exception) {
                _error.value = "Error: ${e.localizedMessage ?: "Unknown error"}"
            } finally {
                _isLoading.value = false
                isLoadingMore = false
            }
        }
    }
}




