package com.eidjord.Tablr.Table.Repository

import com.eidjord.Tablr.Table.Model.DinnerTable
import org.springframework.data.repository.ListCrudRepository

interface DinnerTableRepository: ListCrudRepository<DinnerTable, Long> {
}