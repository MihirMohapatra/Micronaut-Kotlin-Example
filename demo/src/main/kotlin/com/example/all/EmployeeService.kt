package com.example.all

import com.example.all.EmployeeDto
import jakarta.inject.Singleton

@Singleton
class EmployeeService {
    fun saveEmployee(employee: Employee): EmployeeDto {
        val res = EmployeeDto(
            name = "Mihir",
            email = "mihir@gmail.com",
            city = "Udala",
            salary = 2000L
        )
        return res
    }

    fun getAll(): List<EmployeeDto> = listOf(EmployeeDto(
        name = "Mihir",
        email = "mihir@gmail.com",
        city = "Udala",
        salary = 2000L
    ),
        EmployeeDto(
            name = "Ram",
            email = "Ram@gmail.com",
            city = "Rome",
            salary = 3000L
        )
    )

}