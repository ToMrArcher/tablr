package com.eidjord.Tablr.Reservations.Service

import com.eidjord.Tablr.Reservations.Repository.ReservationRepository
import com.eidjord.Tablr.Reservations.Repository.TableReservationRepository
import org.springframework.stereotype.Service

@Service
class ReservationService(
    private val reservationRepository: ReservationRepository,
    private val tableReservationRepository: TableReservationRepository,

) {

}