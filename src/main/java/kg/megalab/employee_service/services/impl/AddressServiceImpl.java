package kg.megalab.employee_service.services.impl;

import kg.megalab.employee_service.mappers.AddressMapper;
import kg.megalab.employee_service.models.Address;
import kg.megalab.employee_service.models.Employee;
import kg.megalab.employee_service.models.dto.AddressDto;
import kg.megalab.employee_service.repo.AddressRepo;
import kg.megalab.employee_service.services.AddressService;
import org.springframework.stereotype.Service;

@Service
public class AddressServiceImpl implements AddressService {

    private final AddressRepo addressRepo;
    private final AddressMapper addressMapper;

    public AddressServiceImpl(AddressRepo addressRepo) {
        this.addressRepo = addressRepo;
        this.addressMapper = AddressMapper.INSTANCE;
    }



    @Override
    public void save(AddressDto addressDto, Employee employee) {
        Address address = addressMapper.addressDtoToAddress(addressDto, employee);
        System.out.println(address);
        addressRepo.save(address);
    }
}
