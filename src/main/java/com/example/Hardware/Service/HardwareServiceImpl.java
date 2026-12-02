package com.example.Hardware.Service;

import com.example.Hardware.Domain.Hardware;
import com.example.Hardware.Domain.HardwareDTO;

import com.example.Hardware.Repository.SpringDataHardwareRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class HardwareServiceImpl implements  HardwareService{
    private final SpringDataHardwareRepository hardwareRepository;


 /*   public Hardware getHardwareByName(String name) {
        return hardwareRepository.getHardwareByName(name);
    }

  */


    @Override
    public List<Hardware> findAll() {
        return hardwareRepository.findAll();
    }

  /*  @Override
    public List<HardwareDTO> getHardwareDTO() {

        return hardwareRepository.findAll()
                .stream()
                .map(h -> new HardwareDTO(
                        h.getNaziv(),
                        h.getCijena()
                ))
                .toList();
    }

   */

    @Override
    public Hardware save(Hardware hardware) {
        return hardwareRepository.save(hardware);
    }

  /*  @Override
    public Optional<HardwareDTO> updateHardware(HardwareDTO hardwareDTO, Integer id) {
        return Optional.empty();
    }
   */

    @Override
    public boolean findById(Integer id){
        return hardwareRepository.findById();
    }

 /*   @Override
    public Optional<HardwareDTO> updateHardware(HardwareDTO hardwareDTO, Integer id){
        Optional<Hardware> updateHardwareOptional = hardwareRepository.updateHardware(convertHardwareDtoToHardware(hardwareDTO), id);

        if (updateHardwareOptional.isPresent()) {
            return Optional.of(
                    convertHardwareDtoToHardwareDTO(
                            updateHardwareOptional.get()
                    )
            );
        }
        return Optional.empty();
    }

  */
    @Override
    public boolean deleteById(Integer id) {
        return hardwareRepository.deleteById();
    }
}
