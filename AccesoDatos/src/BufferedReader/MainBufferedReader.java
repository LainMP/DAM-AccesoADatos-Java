package BufferedReader;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import org.w3c.dom.ls.LSOutput;

import java.io.*;
import java.util.Scanner;

public class MainBufferedReader {

    public static Scanner sc = new Scanner(System.in);


    public static void main(String[] args) throws IOException {

        try{
            FileReader fichero = new FileReader("C:\\Users\\lainm\\IdeaProjects\\AccesoDatos\\src\\BufferedReader\\MainBufferedReader.java");
            BufferedReader br = new BufferedReader(fichero);
            String linea;
            System.out.println("Iniciando a leer");
            //System.out.println(br.readLine());
            while((linea = br.readLine()) != null){
                System.out.println(linea);
            }

        }catch(FileNotFoundException e){

            System.out.println("ERROR: No se encontro el archivo");
        }catch(IOException e){
            System.out.println("ERROR: No se leyó la linea");
        }


    }
}