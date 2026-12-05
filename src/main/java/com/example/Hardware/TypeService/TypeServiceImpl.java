package com.example.Hardware.TypeService;

import com.example.Hardware.Domain.Type;
import com.example.Hardware.Repository.SpringDataTypeRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor

public class TypeServiceImpl implements  TypeService{
    private SpringDataTypeRepository springDataTypeRepository;

    @Override
    public List<Type> findAllHardwares() {
        return  springDataTypeRepository.findAll();
    }

    @Override
    public Optional<Type> findTypeById(Integer id) {
        return springDataTypeRepository.findById(id);
    }

    @Override
    public Type saveType(Type type) {
       return  springDataTypeRepository.save(type);
    }

    @Override
    public boolean deleteById(Integer id) {
        if(springDataTypeRepository.existsById(id)){
        springDataTypeRepository.deleteById(id);
        return true;
        }
        return false;
    }

    @Override
    public Type updateType(@PathVariable Integer id,@RequestBody Type type) {
        Type t = springDataTypeRepository.findById(id).orElseThrow(()->new RuntimeException("Typ nije pronadjen"));

        t.setNaziv(type.getNaziv());
        t.setHardware(type.getHardware());

        return springDataTypeRepository.save(t);
    }
}
