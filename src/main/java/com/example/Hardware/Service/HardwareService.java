package com.example.Hardware.Service;

import com.example.Hardware.Domain.Hardware;

import java.util.List;
import java.util.Optional;

public interface HardwareService {

    List<Hardware> findAll();
    /*   List<HardwareDTO> getHardwareDTO();
    Hardware getHardwareByName(String name);

  */
    Hardware saveHardware(Hardware hardware);
    /*Optional<HardwareDTO> updateHardware(HardwareDTO hardwareDTO, Integer id);
     */



    Optional<Hardware> findHardwareById(Integer id);

    Hardware updateHardware(Integer id, Hardware hardware);
    boolean deleteHardware(Integer id);
}
