package com.eidjord.Tablr.Table.Model

import com.eidjord.Tablr.Reservations.Model.TableReservation
import com.eidjord.Tablr.Restaurant.Model.Restaurant
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.OneToMany

@Entity
class DinnerTable(
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    val id: Long? = null,
    val chairs: Int,
    @ManyToOne
    @JoinColumn(name = "restaurant_id")
    val restaurant: Restaurant,
    @OneToMany(mappedBy = "dinnerTable")
    val tableReservation: List<TableReservation>? = emptyList<TableReservation>()
) {
}