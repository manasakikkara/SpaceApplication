package com.example.spaceapplication.ui.theme.retrofit

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.spaceapplication.ui.theme.SpaceRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SpaceViewModel: ViewModel() {

    val repository: SpaceRepository = SpaceRepository()
    private val _spaceList = MutableStateFlow<List<SpaceItem>>(emptyList())
    val spaceList = _spaceList.asStateFlow()


    fun getSpaceItems(){
        viewModelScope.launch {
            _spaceList.value = repository.getSpaceItemsList()
        }
    }



}