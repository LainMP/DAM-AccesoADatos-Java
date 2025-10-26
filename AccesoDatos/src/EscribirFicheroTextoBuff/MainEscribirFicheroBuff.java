package EscribirFicheroTextoBuff;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class MainEscribirFicheroBuff {

    public static void main(String[] args) {

        try(FileWriter fichero = new FileWriter("C:\\Users\\lainm\\Desktop\\DAM\\escribirBuff.txt")){

            BufferedWriter bw = new BufferedWriter(fichero);

            String linea = "buff";

            for(int i=0; i<3; i++){
                //fichero.write(linea);
                bw.write(linea);
            }
            bw.close();

        }catch(IOException e){
            System.out.println("ERROR: No se pudo escribir el fichero");
        }

    }
}