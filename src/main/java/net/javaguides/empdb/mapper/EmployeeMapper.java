package net.javaguides.empdb.mapper;

import net.javaguides.empdb.dto.EmployeeDto;
import net.javaguides.empdb.entity.Employee;

public class EmployeeMapper {

    //maps dto to entity
    public static EmployeeDto mapToEmployeeDto(Employee employee)
    {
        return new EmployeeDto(
                employee.getId(),
                employee.getFirstName(),
                employee.getLastName(),
                employee.getEmail()
        );
    }
    //maps entity to dto
    public static Employee mapToEmployee(EmployeeDto employeeDto)
    {
        return new Employee(
                employeeDto.getId(),
                employeeDto.getFirstName(),
                employeeDto.getLastName(),
                employeeDto.getEmail()
        );
    }
}
