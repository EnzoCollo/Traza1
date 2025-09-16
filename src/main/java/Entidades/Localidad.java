package Entidades;

import lombok.*;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Setter
public class Localidad {
    private String nombreLocalidad;
    private Provincia provinciaLoc;

}
