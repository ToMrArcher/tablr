package com.eidjord.Tablr.Reservations.Repository

import com.eidjord.Tablr.Reservations.Model.Reservation
import org.springframework.data.repository.ListCrudRepository

interface ReservationRepository: ListCrudRepository<Reservation, Long> {
}