package Actividad1;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.io.File;
import java.util.Scanner;

public class MainActividad1 {

    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        File fichero = new File("C:\\Users\\lainm\\Documents\\CFGS DAM\\1º DAM\\PROGRAMACION\\SegundoParcial\\Tema9 - Almacenando datos");

        String[] lista = fichero.list();

        for(String nombre : lista){

            System.out.println(nombre);
        }


    }
}