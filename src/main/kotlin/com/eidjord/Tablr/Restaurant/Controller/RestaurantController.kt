package com.eidjord.Tablr.Restaurant.Controller

import com.eidjord.Tablr.Restaurant.Model.Restaurant
import com.eidjord.Tablr.Restaurant.Service.RestaurantService
import org.springframework.web.bind.annotation.CrossOrigin
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/restaurant")
@CrossOrigin(origins = ["*"])
class RestaurantController(
    var restaurantService: RestaurantService
) {

    @GetMapping()
    fun getRestaurants(): List<Restaurant> {
        return restaurantService.getAllRestaurants()
    }

    @PostMapping()
    fun addRestaurant(@RequestBody restaurant: Restaurant): Restaurant {
        return restaurantService.createRestaurant(restaurant.name)
    }
}