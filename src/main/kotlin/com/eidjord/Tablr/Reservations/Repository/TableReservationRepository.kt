package com.eidjord.Tablr.Reservations.Repository

import com.eidjord.Tablr.Reservations.Model.TableReservation
import org.springframework.data.repository.ListCrudRepository

interface TableReservationRepository: ListCrudRepository<TableReservation, Long> {
}