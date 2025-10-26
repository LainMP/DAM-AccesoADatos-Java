package Actividad4;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.io.File;
import java.util.Scanner;

public class MainActividad4 {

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

            int archivos = 0;
            int directorios = 0;
            int ocultos = 0;
            int visibles = 0;

            for(File f:lista){
                String nombre = f.getName();
                boolean esOculto = f.isHidden();
                String visibilidad = esOculto ? "[OCULTO]" : "[VISIBLE]";
                String tipo = f.isDirectory() ? "[DIR]" : "[FILE]";


                System.out.println(tipo + " " + visibilidad + " " + nombre + " -(" + f.length() + " bytes)");

                if(esOculto){
                    ocultos++;
                }else{
                    visibles++;
                }
                if(f.isDirectory()){
                    directorios++;
                }
                if(f.isFile()){
                    archivos++;
                }
            }

            System.out.println("------RESUMEN------");
            System.out.println("TOTAL : " + (archivos + directorios));
            System.out.println("Archivos : " + archivos);
            System.out.println("Directorios : " + directorios);
            System.out.println("Ocultos : " + ocultos);
            System.out.println("Visibles : " + visibles);
        }
        sc.close();

    }
}