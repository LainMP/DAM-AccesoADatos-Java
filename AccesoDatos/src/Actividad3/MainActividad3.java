package Actividad3;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.io.File;
import java.util.Scanner;

public class MainActividad3 {

    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Introduce la ruta del directorio: ");
        String ruta = sc.nextLine();

        File directorio = new File(ruta);

        if(!directorio.exists()||!directorio.isDirectory()){

            System.out.println("La ruta no es válida o no es un directorio.");

            return;
        }

        File[] lista = directorio.listFiles();

        if(lista == null || lista.length == 0){
            System.out.println("El directorio esta vacio o no existe.");
            return;
        }

        if(lista!=null){
            System.out.println("\nArchivos que se encuentran en el directorio solicitado: " + ruta);
            System.out.println("--------------------------------------");

            for(File f:lista){
                String nombre = f.getName();
                String extension = "";

                int punto = nombre.lastIndexOf(".");
                if(punto > 0 && punto<nombre.length()-1){
                    extension = nombre.substring(punto+1);
                }

                System.out.println(nombre+" ");
                System.out.println("Extension: "+ extension);
                System.out.println("Se puede escribir: " + f.canWrite());
                System.out.println("Se puede leer : " + f.canRead());
                System.out.println("Tamaño: " + f.length() + " bytes");

                if(f.isFile()){
                    System.out.println("[FILE] - Es un fichero");
                }
                if(f.isDirectory()){
                    System.out.println("[DIR] - Es un directorio");
                }
                System.out.println("-------------------------------");
            }
        }
        sc.close();

    }
}