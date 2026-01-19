package net.javaguides.empdb.service.impl;

import lombok.AllArgsConstructor;
import net.javaguides.empdb.dto.EmployeeDto;
import net.javaguides.empdb.entity.Employee;
import net.javaguides.empdb.exceptions.ResourceNotFoundException;
import net.javaguides.empdb.mapper.EmployeeMapper;
import net.javaguides.empdb.repository.EmployeeRepository;
import net.javaguides.empdb.service.EmployeeService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
// creates bean for the class EmployeeServiceImpl
@AllArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    //injected the dependency
    private EmployeeRepository employeeRepository;


    @Override
    public EmployeeDto createEmployee(EmployeeDto employeeDto)
    {
        //converts dto to entity to store in DB
        Employee employee = EmployeeMapper.mapToEmployee(employeeDto);
        //Save in db
        Employee savedEmployee = employeeRepository.save(employee);
        //return to client (convert from entity to dto again)
        return EmployeeMapper.mapToEmployeeDto(savedEmployee);
    }

    @Override
    public EmployeeDto getEmployeeById(Long employeeId) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee not found with this id "+employeeId));
        return EmployeeMapper.mapToEmployeeDto(employee);
    }

    @Override
    public List<EmployeeDto> getAllEmployees() {
        List<Employee> employees = employeeRepository.findAll();
        return employees.stream().map((employee) -> EmployeeMapper.mapToEmployeeDto(employee))
                .collect(Collectors.toList());
    }

    @Override
    public EmployeeDto updateEmployee(Long employeeId, EmployeeDto updatedEmployee) {
         Employee employee = employeeRepository.findById(employeeId).orElseThrow(
                 () -> new ResourceNotFoundException("Employee id mismatch" + employeeId)
         );
         employee.setFirstName(updatedEmployee.getFirstName());
         employee.setLastName(updatedEmployee.getLastName());
         employee.setEmail(updatedEmployee.getEmail());

         Employee updatedEmployeeObj = employeeRepository.save(employee);
         return  EmployeeMapper.mapToEmployeeDto(updatedEmployeeObj);
    }

    @Override
    public void deleteEmployee(Long employeeId) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee not found with this id "+employeeId));

        employeeRepository.deleteById(employeeId);
    }
}
