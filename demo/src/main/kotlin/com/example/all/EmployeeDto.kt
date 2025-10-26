package com.example.all

import io.micronaut.core.annotation.Introspected
import io.micronaut.serde.annotation.Serdeable


@Serdeable
data class EmployeeDto(
   val name: String,
    val email: String,
    val city: String,
    val salary: Long
)