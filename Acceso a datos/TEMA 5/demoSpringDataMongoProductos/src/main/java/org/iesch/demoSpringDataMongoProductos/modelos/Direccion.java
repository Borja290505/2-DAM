package org.iesch.demoSpringDataMongoProductos.modelos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Direccion {
    private String calle;
    private String ciudad;
    private String codigoPostal;


    //Lista de subdocumentos embebidos (1:N)
    private List<LineaPedido>
}
