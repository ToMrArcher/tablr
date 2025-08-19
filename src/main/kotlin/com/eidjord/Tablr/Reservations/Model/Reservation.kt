package com.eidjord.Tablr.Reservations.Model

import com.eidjord.Tablr.Restaurant.Model.Restaurant
import jakarta.persistence.CascadeType
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.OneToMany
import java.time.Duration
import java.time.LocalDateTime

@Entity
class Reservation(
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    val id: Long,
    @OneToMany(mappedBy = "reservation", cascade = [CascadeType.ALL])
    val tableReservations: List<TableReservation>? = emptyList<TableReservation>(),
    @ManyToOne
    @JoinColumn(name = "restaurant_id")
    val restaurant: Restaurant,
    val customerName: String,
    val customerPhoneNumber: String,
    val bookingTime: LocalDateTime? = null,
    val bookingDuration: Duration? = null,
    val guests: Int,
) {}