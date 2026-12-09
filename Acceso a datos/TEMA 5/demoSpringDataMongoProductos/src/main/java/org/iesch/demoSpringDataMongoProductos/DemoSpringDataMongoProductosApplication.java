package org.iesch.demoSpringDataMongoProductos;

import lombok.RequiredArgsConstructor;
import org.iesch.demoSpringDataMongoProductos.modelos.Producto;
import org.iesch.demoSpringDataMongoProductos.repositorio.ProductoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;
import java.util.Optional;

@SpringBootApplication
@RequiredArgsConstructor
public class DemoSpringDataMongoProductosApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(DemoSpringDataMongoProductosApplication.class, args);
	}

	private final ProductoRepository productoRepository;

	@Override
	public void run(String... args) throws Exception {
		System.out.println("---- LIMPIEZA ----");
		productoRepository.deleteAll();

		System.out.println("---- CRUD BASICO ----");
		Producto p1 = Producto.builder().sku("TEC-001").nombre("Teclado mecanico").categoria("Perifericos").precio(89.99).stock(15).etiquetas(List.of("gamming","mecanico","usb")).build();
		Producto p2 = Producto.builder().sku("MON-001").nombre("Monitor 27 4K IPS").categoria("Mo,itores").precio(350.0).stock(8).etiquetas(List.of("4k","ips","oficina")).build();
		Producto p3 = Producto.builder().sku("RAT-001").nombre("Raton inalambrico ergonomico").categoria("Ratones").precio(50.0).stock(0).etiquetas(List.of("inalambrico","Raton","ergonomico")).build();


		productoRepository.saveAll(List.of(p1,p2,p3));


		System.out.println("---- SACAMOS BBDD ----");
		System.out.println("Nº PRODUCTOS GUARDADOS: " + productoRepository.count());
		System.out.println("---- MOSTRAMOS ----");
		System.out.println(productoRepository.findAll());

		p1.setPrecio(79.99);
		Optional<Producto> id_p1 = productoRepository.findById(p1.getId());

		if (id_p1.isPresent()){
			Producto productoBBDD = id_p1.get();
			System.out.println("Muestro el Dirty Checking");
			System.out.println("---- ACTUALIZAMOS LA BBDD ----");
			productoRepository.save(p1);
			System.out.println("CONFIRMAMOS EL CAMBIO");
			Producto productoTrasUpdate = productoRepository.findById(p1.getId()).orElseThrow(()-> new IllegalArgumentException("No se ha encontrado"));
			System.out.println(productoTrasUpdate);
		}


	}

}
