package Actividad5;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.Scanner;

public class MainActividad5 {

    public static Scanner sc = new Scanner(System.in);
    public static ClienteManager cm = new ClienteManager();

    public static void main(String[] args) {

        int opcion;

        cm.cargarLista();

        do{
            mostrarMenu();
            opcion = Integer.parseInt(sc.nextLine());
            switch (opcion){
                case 1 -> creaCliente() ;
                case 2 -> mostrarClientesActivos();
            }

        }while(opcion !=0);

        System.out.println("SALIENDO DEL PROGRAMA");

    }


    public static void mostrarMenu(){
        System.out.println("-----Gestion de Clientes-----");
        System.out.println("1. Registrar Cliente");
        System.out.println("2. Listar Clientes activos");
        System.out.println("0. Salir");

    }

    public static void creaCliente(){
        int id;
        String nombre;
        String email;
        String activo;
        boolean active = false;
        System.out.println("Ingrese el id del cliente: ");
        id = Integer.parseInt(sc.nextLine());
        System.out.println("Ingrese el nombre del cliente: ");
        nombre = sc.nextLine();
        System.out.println("Ingrese el email del cliente: ");
        email = sc.nextLine();
        System.out.println("El cliente esta activo? SI : NO");
        activo = sc.nextLine();
        if(activo.toLowerCase().equals("si")){
            active = true;
        }
        Cliente c = new Cliente(id, nombre, email, active);
        cm.registrarCliente(id, nombre, email, active);
    }
    public static void mostrarClientesActivos(){
        cm.mostrarActivos();
    }

}