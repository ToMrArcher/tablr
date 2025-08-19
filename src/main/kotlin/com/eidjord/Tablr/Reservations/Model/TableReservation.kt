package com.eidjord.Tablr.Reservations.Model

import com.eidjord.Tablr.Table.Model.DinnerTable
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne

@Entity
class TableReservation(
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    val id: Long,
    @ManyToOne
    @JoinColumn(name = "dinnertable_id")
    val dinnerTable: DinnerTable,
    @ManyToOne
    @JoinColumn(name = "reservation_id")
    val reservation: Reservation,
) {
}