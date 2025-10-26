package SerializablePersona;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class MainSerializablePersona {

    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) throws FileNotFoundException {

        ArrayList<Persona> personas = new ArrayList<>();

        Persona p1 = new Persona("Julia", 34);
        Persona p2 = new Persona("Ana", 58);
        personas.add(p1);
        personas.add(p2);

        File fichero = new File("C:\\Users\\lainm\\Desktop\\DAM\\personas.dat");



        try(FileOutputStream fis = new FileOutputStream(fichero)){
            ObjectOutputStream oos = new ObjectOutputStream(fis);
                oos.writeObject(personas);
        }catch(IOException e){
            System.out.println("Error al escribir el fichero");
        }

    }
}