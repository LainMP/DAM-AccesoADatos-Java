package Actividad6;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Scanner;

/**
 * Crea un programa en Java que reciba un identificador de empleado desde la línea de comandos y visualice sus datos.
 * Si el empleado no existe debe visualizar un mensaje indicándolo.
 * */

public class MainActividad6 {

    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        try {
            RandomAccessFile raf = new RandomAccessFile("C:\\Users\\lainm\\Desktop\\DAM\\empleados1.dat", "r");

            System.out.println("Introduce el identificador del empleado");
            int id = sc.nextInt();

            // SABER EL TAMAÑO DE TU FICH
            //raf.length();

            //Conocer estructura del registro
            //4+20+10+8 = 42 bytes cada registro

            //Para que narices sirve el seek
            //acceso a una linea en concreto de manera calculada
            //Seek (id - 1) * 42
            //Ya no me hace falta el bucle while del puntero
            int posicion = (id -1) * 42;
            raf.seek(posicion);
            //String apellido = raf.readChar();

            //System.out.printf("Id: %d, Apellido %s, Nombre %s, salario %.2f€ \n", id, apellidoS.trim(), nombreS.trim(), salario);

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }catch(IOException e){
            e.printStackTrace();
        }

    }
}