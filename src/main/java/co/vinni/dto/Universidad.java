package co.vinni.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
@Getter
@Setter
@NoArgsConstructor

public class Universidad {
    private String nombre;
    private String direccion;
    private List<Docente> docentes;
}
