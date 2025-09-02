package kg.megalab.employee_service.services;

import jakarta.validation.Valid;
import kg.megalab.employee_service.models.Employee;
import kg.megalab.employee_service.models.dto.AddressDto;

public interface AddressService{
    void save(@Valid AddressDto address, Employee employee);
}
