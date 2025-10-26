package InsertarDatosEmpleados;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Scanner;

/**
 *
 * */

public class MainIDEmpleados {

    public static void main(String[] args) throws FileNotFoundException, IOException {

        try {
            RandomAccessFile raf = new RandomAccessFile("C:\\Users\\lainm\\Desktop\\DAM\\empleados1.dat", "rw");
            int[] id = {1, 2, 3, 4};
            String[] apellidos = {"Gomez", "Perez", "Martin", "Antonio"};
            String[] nombre = {"Ana", "Fernando", "Jose", "Lucia"};
            double[] salarios = {850.60, 700.90, 566.90, 4500.90};
            // Escribmos cada empleado en el fichero cuidado tipos primitivos!!!
            //Utilizar un for para recorrer y escribir no olvides cerrar
            //  fichero una vez agregues a todos los empleados

            //Buffer para almacenar el nombre y el apellido y de esta forma
            //Otorgar un espacio en memoria
            StringBuffer bufferApe = null;
            StringBuffer bufferNom = null;

            //Escribimos cada uno de los empleados en el fichero
            for (int i=0; i<id.length; i++) {
                raf.writeInt(id[i]); //Inserta id
                bufferApe = new StringBuffer(apellidos[i]);
                bufferNom = new StringBuffer(nombre[i]);
                bufferApe.setLength(20);// 20 caracteres para ape
                bufferNom.setLength(10); // 10 caracteres para nombre
                raf.writeChars(bufferApe.toString()); //Insertar ape
                raf.writeChars(bufferNom.toString()); //Insertar nom
                raf.writeDouble(salarios[i]);//Inserta salario

            }
            raf.close(); //Cierras fichero después de utilizarlo
        } catch (FileNotFoundException ex) {
            ex.printStackTrace();
        }
        catch (IOException ex) {
            ex.printStackTrace();
        }


    }
}