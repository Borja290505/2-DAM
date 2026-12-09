package org.iesch.demoSpringDataMongoProductos.modelos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.swing.text.Document;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LineaPedido {
    private String skuProducto;
    private String nombreProducto;
    private Integer cantidad;
    private Double precioUnitario;

    public Double getSubtotal(){
        return cantidad * precioUnitario;
    }
}
