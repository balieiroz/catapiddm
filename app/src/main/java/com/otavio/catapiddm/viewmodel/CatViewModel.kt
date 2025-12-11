package com.otavio.catapiddm.viewmodel

import androidx.lifecycle.*
import com.otavio.catapiddm.data.model.CatImage
import com.otavio.catapiddm.data.repository.CatRepository
import kotlinx.coroutines.launch

class CatViewModel : ViewModel() {

    private val repo = CatRepository()

    private val _cats = MutableLiveData<List<CatImage>>()
    val cats: LiveData<List<CatImage>> = _cats

    fun fetchCats() {
        viewModelScope.launch {
            try {
                _cats.value = repo.loadCats()
            } catch (e: Exception) {
                _cats.value = emptyList()
            }
        }
    }
}
