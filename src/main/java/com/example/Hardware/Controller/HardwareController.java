package com.example.Hardware.Controller;

import com.example.Hardware.Domain.Hardware;
import com.example.Hardware.Repository.SpringDataHardwareRepository;

import com.example.Hardware.Service.HardwareService;
import lombok.AllArgsConstructor;


import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/hardware")
@AllArgsConstructor
public class HardwareController {

    private  final HardwareService hardwareService;
    private SpringDataHardwareRepository springDataHardwareRepository;

    @GetMapping()
    public List<Hardware> findAll() {
        return springDataHardwareRepository.findAll();
    }
    @GetMapping("/{id}")
    public Hardware findHardwareById(@PathVariable Integer id) {

        return springDataHardwareRepository.findById(id).orElse(null);
    }
    @PostMapping
    public Hardware saveHardware(@RequestBody Hardware hardware){
        return springDataHardwareRepository.save(hardware);
    }
    @PutMapping("/{id}")
    public Hardware updateHardware(@PathVariable Integer id, @RequestBody Hardware hardware){
        return hardwareService.updateHardware(id, hardware);
    }

    @DeleteMapping("/{id}")
    public void  deleteHardware(@PathVariable  Integer id){
       hardwareService.deleteHardware(id);
    }
}

    /*@GetMapping("/{naziv}")
    public Hardware getHardwareByName(@PathVariable String naziv) {
        return hardwareService.getHardwareByName(naziv);
    }


    @PostMapping
    public Hardware save(@Valid @RequestBody Hardware Hardware){
        Hardware generatedId = hardwareService.save(Hardware);
        return generatedId;
    }
    @PutMapping("/{id}")
    public ResponseEntity<?> hardwareUpdate(@Valid @RequestBody HardwareDTO hardwareDTO, @PathVariable Integer id){
        if(hardwareService.findByid(id)) {
            hardwareService.updateHardware(hardwareDTO, id);
            return  ResponseEntity.ok(hardwareDTO);
        }
        else {
            return  ResponseEntity.notFound().build();
        }
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> hardwareDelete(@PathVariable Integer id) {
        if (hardwareService.deleteHardware(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

     */

