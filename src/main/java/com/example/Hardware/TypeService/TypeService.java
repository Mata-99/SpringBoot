package com.example.Hardware.TypeService;

import com.example.Hardware.Domain.Hardware;
import com.example.Hardware.Domain.Type;

import java.util.List;
import java.util.Optional;

public interface TypeService {

   List<Type> findAllHardwares();
   Optional<Type> findTypeById(Integer id);
   Type saveType(Type type);
   boolean deleteById(Integer id);
   Type updateType(Integer id, Type type);

}
