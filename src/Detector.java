import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Collections;

public class Detector{

    public static void main(String[] args) {

        try {

            boolean encontroRedActiva = false;

            for (NetworkInterface red :
                    Collections.list(NetworkInterface.getNetworkInterfaces())) {

                if (red.isUp() && !red.isLoopback()) {

                    encontroRedActiva = true;

                    System.out.println("--------------------------------");
                    System.out.println("Red activa: " + red.getDisplayName());
                    System.out.println("Nombre interno: " + red.getName());

                    byte[] mac = red.getHardwareAddress();

                    if (mac != null) {

                        System.out.print("Dirección MAC: ");

                        for (int i = 0; i < mac.length; i++) {

                            System.out.printf(
                                    "%02X%s",
                                    mac[i],
                                    i < mac.length - 1 ? "-" : ""
                            );
                        }

                        System.out.println();
                    }

                    System.out.println("Direcciones IP:");

                    for (InetAddress direccion :
                            Collections.list(red.getInetAddresses())) {

                        System.out.println(" - " + direccion.getHostAddress());
                    }
                }
            }

            if (!encontroRedActiva) {

                System.out.println("No se encontraron redes activas.");
            }

        } catch (SocketException e) {

            System.err.println(
                    "No se pudo obtener la información de las redes: "
                            + e.getMessage()
            );
        }
    }
}