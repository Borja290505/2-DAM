package org.iesch.demoSpringDataMongoProductos.modelos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document(collection = "pedidos")
public class Pedido {

    @Id
    private String id;

    private String codigoPedido;
    private String email;
    private LocalDateTime fecha;
    private String estado;

    //Subdocumento embebido (1:1) Mongo
    private Direccion direccionEnvio;
}
