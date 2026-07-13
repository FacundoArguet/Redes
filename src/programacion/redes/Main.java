package programacion.redes;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la red: ");
        String red = sc.nextLine();
        System.out.println("ANALIZANDO");
        Escaneo e = new Escaneo();
        e.escanear(red);

        sc.close();
    }
}