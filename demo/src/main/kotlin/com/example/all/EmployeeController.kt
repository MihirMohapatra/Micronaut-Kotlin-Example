package com.example.all

import com.example.all.EmployeeDto
import com.example.all.EmployeeService
import io.micronaut.http.HttpResponse
import io.micronaut.http.annotation.Body
import io.micronaut.http.annotation.Controller
import io.micronaut.http.annotation.Get
import io.micronaut.http.annotation.Post

@Controller("/api/employee/")
class EmployeeController(
    private val employeeService: EmployeeService
) {

    @Post("save")
    fun saveEmployee(@Body employee: Employee): HttpResponse<EmployeeDto> {
        return HttpResponse.created(employeeService.saveEmployee(employee))
    }

    @Get("all")
    fun getAllEmployee() = HttpResponse.ok( employeeService.getAll())
}