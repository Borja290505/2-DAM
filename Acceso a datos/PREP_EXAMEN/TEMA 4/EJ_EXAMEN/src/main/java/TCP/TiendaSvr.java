package TCP;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.DatagramSocket;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.List;

public class TiendaSvr {
    static final List<Producto> PRODUCTOS = List.of(
          new Producto("Teclado",25.50,10),
          new Producto("Raton",12,15),
          new Producto("Monitor",149.99,3),
          new Producto("Auriculares",55.50,6)
    );

    static void main(String[] args) throws IOException {
        ServerSocket servidor = new ServerSocket(6000);
        while (true){
            Socket cliente = servidor.accept();
            new Thread(() ->atender(cliente)).start();
        }
    }

    static void atender(Socket cliente){
        try (
                DataInputStream in = new DataInputStream(cliente.getInputStream());
                DataOutputStream out = new DataOutputStream(cliente.getOutputStream())
        ){
            String op = in.readUTF();
            if (op.equals("LISTA")){
                out.writeUTF(listar());
            }else if(op.equals("CONSULTAR")){
                out.writeUTF(consultar(in.readUTF()));
            }else if(op.equals("COMPRAR")){
                String nombre = in.readUTF();
                int cantidad = in.readInt();
                out.writeUTF(comprar(nombre,cantidad));
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static String listar(){
        String lista = "";
        for (Producto p : PRODUCTOS){
            lista += p + "\n";
        }
        return lista;
    }

    static Producto buscar(String nombre){
        for (Producto p : PRODUCTOS){
            if (p.nombre.equalsIgnoreCase(nombre)){
                return p;
            }
        }
        return null;
    }

    static String consultar(String nombre){
        Producto p = buscar(nombre);
        if (p==null){
            return "No hay ningun producto con ese nombre";
        }
        return p.toString();
    }
    static synchronized String comprar(String nombre, int cantidad){
        Producto p = buscar(nombre);
        if (p==null){
            return "No hay ningun producto con ese nombre";
        }
        p.Stock -= cantidad;
        return "Compra realizada: " + nombre + " de una cantidad de " + cantidad + "unidades";
    }

}
