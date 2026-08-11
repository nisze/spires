package com.udacity.project.spire.data.remote.dto

import com.google.gson.annotations.SerializedName

/**
 * Data Transfer Object for Building API response.
 * Maps JSON from AWS Lambda API to Kotlin data classes.
 */
data class BuildingDto(
    @SerializedName("id")
    val id: Int,
    
    @SerializedName("name")
    val name: String,
    
    @SerializedName("city")
    val city: CityDto,
    
    @SerializedName("country")
    val country: CountryDto,
    
    @SerializedName("height_m")
    val heightMeters: Double,
    
    @SerializedName("floors")
    val floors: Int,
    
    @SerializedName("year_completed")
    val yearCompleted: Int,
    
    @SerializedName("architectural_style")
    val architecturalStyle: String,
    
    @SerializedName("image_url")
    val imageUrl: String,
    
    @SerializedName("description")
    val description: String
)

/**
 * DTO for nested City object in API response.
 */
data class CityDto(
    @SerializedName("id")
    val id: Int,
    
    @SerializedName("name")
    val name: String,
    
    @SerializedName("country_id")
    val countryId: Int
)

/**
 * DTO for nested Country object in API response.
 */
data class CountryDto(
    @SerializedName("id")
    val id: Int,
    
    @SerializedName("name")
    val name: String,
    
    @SerializedName("code")
    val code: String
)