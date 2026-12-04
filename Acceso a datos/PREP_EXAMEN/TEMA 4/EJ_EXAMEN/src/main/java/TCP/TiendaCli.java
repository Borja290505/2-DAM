package TCP;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Scanner;

public class TiendaCli {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true){
            System.out.println("Listar producto - Consulta - Comprar");
            String op = sc.nextLine();

            if (op.equals("0")) break;

            if (!op.equals("1") && !op.equals("2") && !op.equals("3")){
                System.out.println("Introduce una opcion valida");
            }

            String nombre = "";
            int cantidad = 0;

            if (op.equals("2") || op.equals("3")){
                System.out.println("Producto: ");
                nombre = sc.nextLine();
            }
            if (op.equals("3")){
                System.out.println("Cantidad: ");
                cantidad = sc.nextInt();
                sc.nextLine();
            }

            try (
                    Socket s = new Socket("127.0.0.1",6000);
                    DataOutputStream out = new DataOutputStream(s.getOutputStream());
                    DataInputStream in = new DataInputStream(s.getInputStream())
                    ){
                if (op.equals("1")){
                    out.writeUTF("LISTA");
                } else if (op.equals("2")) {
                    out.writeUTF("CONSULTAR");
                    out.writeUTF(nombre);
                }else{
                    out.writeUTF("COMPRAR");
                    out.writeUTF(nombre);
                    out.writeInt(cantidad);
                }
                System.out.println(in.readUTF());

            } catch (UnknownHostException e) {
                throw new RuntimeException(e);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
