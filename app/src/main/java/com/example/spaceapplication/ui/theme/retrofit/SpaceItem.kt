package com.example.spaceapplication.ui.theme.retrofit

data class SpaceItem(val flight_number:Int,val mission_name: String,
    val mission_id: List<Any>, val upcoming: Boolean,val launch_year: String,
    val launch_date_unix: Long,val launch_date_utc: String,val launch_date_local: String,
    val is_tentative: Boolean,val tentative_max_precision: String,val tbd: Boolean,
    val launch_window:Int,val links: Links)                {
}

data class Links(val mission_patch: String,val mission_patch_small: String)