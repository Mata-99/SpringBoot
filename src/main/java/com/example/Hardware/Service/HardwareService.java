package com.example.Hardware.Service;

import com.example.Hardware.Domain.Hardware;
import com.example.Hardware.Domain.HardwareDTO;

import java.util.List;
import java.util.Optional;

public interface HardwareService {

    List<Hardware> findAll();
    /*   List<HardwareDTO> getHardwareDTO();
    Hardware getHardwareByName(String name);

  */
    Hardware save(Hardware hardware);
    /*Optional<HardwareDTO> updateHardware(HardwareDTO hardwareDTO, Integer id);
     */

    boolean findById(Integer id);

    boolean deleteById(Integer id);
}
