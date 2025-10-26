package Actividad2;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.io.File;

public class MainActividad2 {

    public static void main(String[] args) {
        System.out.println("Introduce la ruta del directorio: ");
        String ruta="C:\\Users\\lainm\\Documents\\CFGS DAM\\1º DAM\\PROGRAMACION\\SegundoParcial\\Tema9 - Almacenando datos";

        File directorio = new File(ruta);

        if(!directorio.exists()||!directorio.isDirectory()){

            System.out.println("La ruta no es válida");

            return;
        }
        System.out.println("\nArchivos que se encuentran en el directorio solicitado: ");
        System.out.println("--------------------------------------");

        File[] lista = directorio.listFiles();

        if(lista!=null){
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


    }
}