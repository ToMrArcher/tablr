package com.eidjord.Tablr.Restaurant.Service

import com.eidjord.Tablr.Restaurant.Model.Restaurant
import com.eidjord.Tablr.Restaurant.Repository.RestaurantRepository
import com.eidjord.Tablr.Table.Service.DinnerTableService
import org.springframework.stereotype.Service
import kotlin.jvm.optionals.getOrNull

@Service
class RestaurantService(
    private val restaurantRepository: RestaurantRepository,
    private val dinnerTableService: DinnerTableService,
) {

    fun getAllRestaurants(): List<Restaurant> {
        return restaurantRepository.findAll()
    }

    fun getRestaurantById(id: Long): Restaurant? {
        return restaurantRepository.findById(id).getOrNull()
    }

    fun createRestaurant(name: String): Restaurant {
        val restaurant = Restaurant(
            name = name
        )

        return restaurantRepository.save(restaurant)
    }

    fun addTableToRestaurant(restaurant: Restaurant, chairs: Int) {
        dinnerTableService.addDinnerTableToRestaurant(restaurant, chairs)
    }
}