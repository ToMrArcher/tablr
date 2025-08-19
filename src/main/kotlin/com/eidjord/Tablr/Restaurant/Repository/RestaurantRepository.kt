package com.eidjord.Tablr.Restaurant.Repository

import com.eidjord.Tablr.Restaurant.Model.Restaurant
import org.springframework.data.repository.ListCrudRepository

interface RestaurantRepository: ListCrudRepository<Restaurant, Long> {
    fun findByName(name: String): Restaurant?
}