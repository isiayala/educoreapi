package com.educore.educoreapi.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Estudiante {

    @Id
    private Integer id;
    private String name;
    private String curso;
    private String fechaInscripcion;


}
