package com.example.spaceapplication.ui.theme

import com.example.spaceapplication.ui.theme.retrofit.RetorfitInstance
import com.example.spaceapplication.ui.theme.retrofit.SpaceItem

class SpaceRepository {

    suspend fun getSpaceItemsList():List<SpaceItem>{
        val api = RetorfitInstance.api
        return api.getSpaceItemsList(1,100)
    }



}