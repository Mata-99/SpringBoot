package com.example.Hardware.Controller;

import com.example.Hardware.Domain.Hardware;
import com.example.Hardware.Domain.Type;
import com.example.Hardware.Repository.SpringDataTypeRepository;
import com.example.Hardware.TypeService.TypeService;
import jakarta.persistence.criteria.CriteriaBuilder;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/type")
@AllArgsConstructor
public class TypeController {
    private SpringDataTypeRepository springDataTypeRepository;
    private final TypeService typeService;

    @GetMapping
    public List<Type> findAllHardwares(){
        return springDataTypeRepository.findAll();
    }
    @PostMapping
    public Type saveType(@RequestBody  Type type){
        return springDataTypeRepository.save(type);
    }
    @DeleteMapping("/{id}")
    public boolean deleteById(@PathVariable  Integer id) {


        springDataTypeRepository.deleteById(id);
        return false;
    }
    @PutMapping("/{id}")
    public Type updateType(@PathVariable Integer id, @RequestBody Type type){
        return  typeService.updateType(id, type);
    }
    @GetMapping("/{id}")
    public Optional<Type> findTypeById(@PathVariable Integer id){
        return Optional.ofNullable(springDataTypeRepository.findById(id).orElse(null));
    }
}
