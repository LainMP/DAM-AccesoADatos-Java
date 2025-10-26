package InsertarDatosEmpleados;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.


import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;


public class LeerEmpleadosRaf {



    public static void main(String[] args) throws IOException {
        try {
            RandomAccessFile raf = new RandomAccessFile("C:\\Users\\lainm\\Desktop\\DAM\\empleados1.dat", "r");
            //Número total de páginas que puede tener el fichero
            // Tamaño total del fichero en bytes
            System.out.println(raf.length());
            // Posición actual del cursor (puntero) dentro del fichero
            // lo da en bytes
            //La pag que estamos leyendo
            System.out.println(raf.getFilePointer());
            char apellido[] = new char[20];
            char nombre[] = new char[10];

            while (raf.getFilePointer() < raf.length()) {
                //Leemos los datos en el mismo orden en que los escribimos
                int id =  raf.readInt();

                for (int i = 0; i < apellido.length; i++) {
                    apellido[i] = raf.readChar();
                }
                String apellidoS = new String(apellido);

                for  (int i = 0; i < nombre.length; i++) {
                    nombre[i] = raf.readChar();
                }
                String nombreS = new String(nombre);

                double salario = raf.readDouble();

                System.out.printf("Id: %d, Apellido %s, Nombre %s, salario %.2f€ \n", id, apellidoS.trim(), nombreS.trim(), salario);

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