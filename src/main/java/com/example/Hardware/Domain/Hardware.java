package com.example.Hardware.Domain;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Hardware {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Integer id;
    private String naziv;
    private  String sifra;
    private  Double cijena;
    private Integer kolicinaNaStanju;


    @ManyToOne
    @JoinColumn(name = "type_id")
    private  Type type;

}