package FicherosBinarios;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.io.*;
import java.util.Scanner;

/**
 * Tres valores
 * Temperatura en double --> 24.6 , 31.2 27.8
 * Humedades entero --> 60,75,60
 * Un boolean que captura si ha llovido o no ha llovido
 *
 * FileInputStream --> Para Entrada de datos
 * FileOutputStream --> Pare la salida de datos
 *
 * Ambas trabajan CON FLUJOS DE BYTES!!!!
 *
 * eSCRIBIR --> Para escribir en un fichero binario vamos a necesitar
 *     DataOutputStream
 *
 * */

public class MainFicherosBinarios {

    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        double[] temp = {24.6,31.2,27.8};
        int[] wet = {60, 75, 60};
        boolean[] llueve = new boolean[3];
        String[] provincia = {"Palencia", "Leon", "Zamora"};

        double temperatura ;
        int humedad;
        boolean lluvia;
        String prov;

        File fichero = new File("C:\\Users\\lainm\\Desktop\\DAM\\tiempo.dat");

        try(FileInputStream fis = new FileInputStream(fichero)){
            try {
                DataInputStream dis = new DataInputStream(fis);
                while (true) {
                    prov = dis.readUTF();
                    temperatura =dis.readDouble();
                    humedad = dis.readInt();
                    lluvia = dis.readBoolean();
                    System.out.println("Medición: " + "Provincia - " + prov + " - " + temperatura + "Cº Humedad: " + humedad
                    + "% Lluvia: " + (lluvia ? "SI":"NO"));
                }

            }catch (EOFException e){
                System.out.println("No se han encontrado mas registros - " + e.getMessage());
            }

        }catch(IOException e){
            System.out.println("Error al abrir fichero - " + e.getMessage());
        }

        try(FileOutputStream fos = new FileOutputStream(fichero);){
            DataOutputStream dos = new DataOutputStream(fos);
            for(int i = 0; i < temp.length; i++){
                dos.writeBytes(provincia[i]);
                dos.writeDouble(temp[i]);
                dos.writeInt(wet[i]);
                dos.writeBoolean(llueve[i]);
            }
        }catch(IOException e){
            System.out.println("Error: Fichero no encontrado - " + e.getMessage());
        }

    }
}