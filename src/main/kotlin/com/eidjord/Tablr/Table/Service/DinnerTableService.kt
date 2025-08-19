package com.eidjord.Tablr.Table.Service

import com.eidjord.Tablr.Restaurant.Model.Restaurant
import com.eidjord.Tablr.Table.Model.DinnerTable
import com.eidjord.Tablr.Table.Repository.DinnerTableRepository
import org.springframework.stereotype.Service

@Service
class DinnerTableService (
    private val dinnerTableRepository: DinnerTableRepository
) {
    fun addDinnerTableToRestaurant(restaurant: Restaurant, chairs: Int): DinnerTable
    {
        val dinnertable = DinnerTable(chairs = chairs, restaurant = restaurant)
        return dinnerTableRepository.save(dinnertable)
    }

    fun removeDinnerTable(id: Long) {
        return dinnerTableRepository.deleteById(id)
    }
}