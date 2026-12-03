package com.example.Hardware.Service;

import com.example.Hardware.Domain.Hardware;

import com.example.Hardware.Repository.SpringDataHardwareRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class HardwareServiceImpl implements  HardwareService{
    private final SpringDataHardwareRepository springDataHardwareRepository;


 /*   public Hardware getHardwareByName(String name) {
        return hardwareRepository.getHardwareByName(name);
    }

  */


    @Override
    public List<Hardware> findAll() {
        return springDataHardwareRepository.findAll();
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
    public Hardware saveHardware(Hardware hardware) {
        return springDataHardwareRepository.save(hardware);
    }

  /*  @Override
    public Optional<HardwareDTO> updateHardware(HardwareDTO hardwareDTO, Integer id) {
        return Optional.empty();
    }
   */


    @Override
    public Optional<Hardware> findHardwareById(Integer id) {
        return springDataHardwareRepository.findById(id);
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
 public boolean deleteHardware(Integer id) {

     if(springDataHardwareRepository.existsById(id)){
         springDataHardwareRepository.deleteById(id);
         return true;
     }

     return false;
 }
    @Override
    public Hardware updateHardware(Integer id, Hardware hardware) {
       Hardware h = springDataHardwareRepository.findById(id).orElseThrow(()->new RuntimeException("Hardware nije pronadjen"));

        h.setSifra(hardware.getSifra());
        h.setCijena(hardware.getCijena());
        h.setKolicinaNaStanju(hardware.getKolicinaNaStanju());
        h.setNaziv(hardware.getNaziv());




        return springDataHardwareRepository.save(h);
    }
}
