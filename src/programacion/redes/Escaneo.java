package programacion.redes;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Escaneo {

    public void escanear(String red) {

        for (int i = 1; i <= 254; i++) {

            String ip = red + i;

            try {

                ProcessBuilder pb = new ProcessBuilder(
                        "ping",
                        "-c", "1",   // Envía 1 paquete
                        "-W", "1",   // Espera máxima de 1 segundo
                        ip
                );

                Process proceso = pb.start();

                BufferedReader salida = new BufferedReader(
                        new InputStreamReader(proceso.getInputStream()));

                String linea;
                while ((linea = salida.readLine()) != null) {
                    // Si quieres ver la salida del ping, descomenta:
                    // System.out.println(linea);
                }

                int resultado = proceso.waitFor();

                if (resultado == 0) {
                    System.out.println("✓ " + ip + " está activa");
                }

            } catch (Exception e) {
                System.out.println("Error al comprobar " + ip);
            }
        }
    }
}