package Actividad5;

import java.io.*;
import java.util.ArrayList;

public class ClienteManager {
    private ArrayList<Cliente> clientes = new ArrayList<>();
    public ClienteManager() {}

    public ArrayList<Cliente> getClientes() {
        return clientes;
    }
    public void setClientes(ArrayList<Cliente> clientes) {
        this.clientes = clientes;
    }

    public void registrarCliente(int id, String nombre, String email, boolean active) {
        Cliente cliente = new Cliente(id, nombre, email, active);
        clientes.add(cliente);
        escribeCliente(cliente);
    }
    public void escribeCliente(Cliente c) {
        try(BufferedWriter bw = new BufferedWriter(new FileWriter("RegistroClientes.txt", true))){

                bw.write(String.valueOf(c.getId()));
                bw.write(", ");
                bw.write(c.getNombre());
                bw.write(", ");
                bw.write(c.getEmail());
                bw.write(", ");
                bw.write(c.isActive() ? "ACTIVO" : "NO ACTIVO");
                bw.newLine();

        }catch(IOException e){
            System.out.println("No se pudo guardar la lista");
        }
    }

    public void cargarLista()  {
        try(BufferedReader br = new BufferedReader(new FileReader("RegistroClientes.txt"))){
            String line;
            while((line = br.readLine()) != null){
                Cliente c = Cliente.fromString(line);
                clientes.add(c);
            }

        }catch(FileNotFoundException e){
            System.out.println("No se pudo encontrar la lista" + e.getMessage() + ". Vuelva a intentarlo o cree una nueva.");
        }catch(IOException e){
            System.out.println("No se pudo cargar la lista" + e.getMessage());
        }
    }

    public void mostrarActivos() {
        if (clientes.isEmpty()) System.out.println("Lista de clientes vacía.");
        boolean activoEncontrado = false;
        for (Cliente cliente : clientes) {
            if(cliente.isActive()){
                activoEncontrado = true;
                System.out.print("(" + cliente.getId());
                System.out.print(", " + cliente.getNombre());
                System.out.print(", " + cliente.getEmail() + ")\n");
            }
        }
        if(!activoEncontrado){
            System.out.println("No se encuentran clientes activos");
        }
    }


}
