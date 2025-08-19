package com.eidjord.Tablr.Restaurant.Model

import com.eidjord.Tablr.Reservations.Model.Reservation
import com.eidjord.Tablr.Table.Model.DinnerTable
import jakarta.persistence.CascadeType
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.OneToMany

@Entity
class Restaurant (
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    val id: Long? = null,
    val name: String,
    @OneToMany(mappedBy = "restaurant", cascade = [CascadeType.ALL])
    val dinnerTables: List<DinnerTable>? = emptyList<DinnerTable>(),
    @OneToMany(mappedBy = "restaurant", cascade = [CascadeType.ALL])
    val reservations: List<Reservation>? = emptyList<Reservation>(),
){}