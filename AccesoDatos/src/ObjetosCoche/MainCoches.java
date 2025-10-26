package ObjetosCoche;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.Scanner;

public class MainCoches {

    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

    Coche miCoche = new Coche("Renault","Clio", "Gris");

    miCoche.mostrarInfo();

    miCoche.setModelo("Megane");
    miCoche.setColor("Red");
    miCoche.conducir();
    miCoche.mostrarInfo();
    miCoche.setVelocidad(150);
    miCoche.setVelocidad(120);
    miCoche.conducir();
    miCoche.mostrarInfo();
    miCoche.setVelocidad(50);
    miCoche.conducir();
    miCoche.mostrarInfo();

    }
}