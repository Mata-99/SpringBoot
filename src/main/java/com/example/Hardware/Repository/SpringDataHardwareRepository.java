package com.example.Hardware.Repository;

import com.example.Hardware.Domain.Hardware;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SpringDataHardwareRepository extends JpaRepository<Hardware, Integer> {

    List<Hardware> findAll();

    boolean deleteById();

    boolean findById();


}
